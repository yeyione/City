import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class DibujoAnimado extends JFrame {
    private static final int ANCHO = 800;
    private static final int ALTO = 600;
    
    private BufferedImage imagen;
    private Graphics2D g2d;
    private JLabel label;
    
    public DibujoAnimado() {
        setTitle("Ciudad");
        setSize(ANCHO, ALTO);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        imagen = new BufferedImage(ANCHO, ALTO, BufferedImage.TYPE_INT_RGB);
        g2d = imagen.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        label = new JLabel(new ImageIcon(imagen));
        add(label);
    }
    
    private void actualizar() {
        label.repaint();
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    private void pausa(int milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    public void crearDibujo() {
        Color[] coloresCielo = {
            new Color(255, 180, 100),
            new Color(255, 200, 130),
            new Color(200, 220, 255),
            new Color(150, 200, 255)
        };
        
        int alturaFranja = (ALTO * 2 / 3) / coloresCielo.length;
        for (int i = 0; i < coloresCielo.length; i++) {
            g2d.setColor(coloresCielo[i]);
            g2d.fillRect(0, i * alturaFranja, ANCHO, alturaFranja);
            actualizar();
            pausa(200);
        }
        
        g2d.setColor(new Color(60, 60, 60));
        g2d.fillRect(0, ALTO * 2 / 3, ANCHO, ALTO);
        actualizar();
        pausa(300);
        
        int[][] edificios = {
            {50, 250, 120, ALTO * 2 / 3, 80, 80, 100},
            {180, 200, 100, ALTO * 2 / 3, 100, 100, 120},
            {320, 280, 110, ALTO * 2 / 3, 70, 70, 90},
            {470, 150, 130, ALTO * 2 / 3, 90, 90, 110},
            {640, 220, 120, ALTO * 2 / 3, 85, 85, 105}
        };
        
        for (int[] ed : edificios) {
            g2d.setColor(new Color(ed[4], ed[5], ed[6]));
            g2d.fillRect(ed[0], ed[1], ed[2], ed[3] - ed[1]);
            actualizar();
            pausa(400);
            
            int ventanasY = (ed[3] - ed[1]) / 30;
            for (int vy = 0; vy < ventanasY; vy++) {
                for (int vx = 0; vx < 3; vx++) {
                    int ventanaX = ed[0] + 15 + vx * 30;
                    int ventanaY = ed[1] + 15 + vy * 30;
                    
                    if ((vx + vy) % 2 == 0) {
                        g2d.setColor(new Color(255, 255, 150));
                    } else {
                        g2d.setColor(new Color(40, 40, 50));
                    }
                    g2d.fillRect(ventanaX, ventanaY, 15, 20);
                }
            }
            actualizar();
            pausa(300);
        }
        
        g2d.setColor(new Color(255, 255, 200));
        g2d.fillOval(650, 50, 70, 70);
        actualizar();
        pausa(500);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                DibujoAnimado app = new DibujoAnimado();
                app.setVisible(true);
                new Thread(new Runnable() {
                    public void run() {
                        app.crearDibujo();
                    }
                }).start();
            }
        });
    }
}