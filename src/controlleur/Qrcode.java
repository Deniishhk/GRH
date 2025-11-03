/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlleur;

import com.google.zxing.*;
import com.google.zxing.client.j2se.*;
import com.google.zxing.common.*;
import com.google.zxing.qrcode.*;
import com.itextpdf.text.*;
import java.awt.image.*;
import java.io.*;
import java.nio.file.*;
import javafx.scene.control.*;
import javax.imageio.ImageIO;

/**
 *
 * @author itel
 */
public class Qrcode {
    //generer un QRcode en png
    public static void genererPng(String data,int w,int h, String file){
        try{
          QRCodeWriter writer=new QRCodeWriter();
          BitMatrix mat=writer.encode(data, BarcodeFormat.QR_CODE, w, h);
          Path path=Paths.get(file);
          Files.createDirectories(path.getParent() == null ? Paths.get("."):path.getParent());
          MatrixToImageWriter.writeToPath(mat,"PNG", path);
        }catch(Exception e){
            new Alert(Alert.AlertType.ERROR,"Erreur : "+e.getLocalizedMessage()).showAndWait();
        }
    }
    //ajout dans un une page au pdf contenant un QR code
    public static void ajoutPdf(Document doc,String titre,String donne,int w,int h){
        try{
            //generer une image QR en mémoire sans fichier temporaires
            QRCodeWriter writer=new QRCodeWriter();
            BitMatrix m=writer.encode(donne, BarcodeFormat.QR_CODE, w, h);
            ByteArrayOutputStream baos=new ByteArrayOutputStream();
            MatrixToImageWriter.writeToStream(m, "PNG", baos);
            baos.flush();
            doc.add(new Paragraph(titre));
            Image qr=Image.getInstance(baos.toByteArray());
            qr.scaleToFit(w, h);
            doc.add(qr);
            doc.newPage();
        }catch(Exception e){
            new Alert(Alert.AlertType.ERROR,"Erreur : "+e.getLocalizedMessage()).showAndWait();
        }
    }
    //lecture d'un QR code depuis une image déja charger en mémoire
    public static String lectureImg(BufferedImage image){
        Result mt = null;
        try{
           BufferedImageLuminanceSource source=new BufferedImageLuminanceSource(image);
           BinaryBitmap bitmap=new BinaryBitmap(new HybridBinarizer(source));
           mt=new MultiFormatReader().decode(bitmap);
           return mt.getText();
        }catch(Exception e){
            new Alert(Alert.AlertType.ERROR,"Erreur : "+e.getLocalizedMessage()).showAndWait();
        }
        return mt.getText();
    }
    //Lecture du QR code depuis un fichier image
    public static String LectureFichier(File file){
         BufferedImage bfi = null;
        try{
         bfi= ImageIO.read(file);
        }catch(Exception e){
            new Alert(Alert.AlertType.ERROR,"Erreur : "+e.getLocalizedMessage()).showAndWait();
        }
        return lectureImg(bfi);
    }
}
