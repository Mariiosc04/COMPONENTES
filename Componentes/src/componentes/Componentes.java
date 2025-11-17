/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package componentes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class Componentes  {

    public static void main(String[] args) {
        new Ventana();
    }
}

class Ventana extends JFrame {

    CardLayout cl = new CardLayout();
    JPanel contenedor = new JPanel(cl);

    Menu menu;
    PanelRecoger juego;

    Ventana() {
        super("Recoge el Círculo");
        setSize(500, 330);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        menu = new Menu(this);
        juego = new PanelRecoger(this);

        contenedor.add(menu, "MENU");
        contenedor.add(juego, "JUEGO");
        add(contenedor);

        setVisible(true);
        mostrarMenu();
    }

    void mostrarMenu() { cl.show(contenedor, "MENU"); }
    void iniciarJuego() { cl.show(contenedor, "JUEGO"); juego.requestFocusInWindow(); }
}


class Menu extends JPanel {

    JLabel titulo;
    BotonColor boton;
    CajaSuave caja;

    Menu(Ventana v) {
        setLayout(null);

        titulo = new JLabel("RECOGE EL CÍRCULO", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setBounds(120, 40, 300, 30);
        add(titulo);

        caja = new CajaSuave();
        caja.setBounds(140, 110, 220, 30);
        caja.setText("Nombre...");
        add(caja);

        boton = new BotonColor("JUGAR");
        boton.setBounds(160, 170, 180, 50);
        boton.addActionListener(e -> v.iniciarJuego());
        add(boton);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(new Color(210, 230, 255));
        g.fillRect(0, 0, getWidth(), getHeight());
    }
}


class BotonColor extends JButton {

    private Color normal = new Color(255, 130, 0);
    private Color hover = new Color(255, 200, 0);

    boolean estaEncima = false;

    BotonColor(String txt) {
        super(txt);
        setFocusPainted(false);
        setFont(new Font("Arial", Font.BOLD, 18));
        setContentAreaFilled(false);

        addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseMoved(MouseEvent e) {
                if (estaEncima)
                    setText("JUGAR ("+e.getX()+", "+e.getY()+")");
            }
        });

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                estaEncima = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                estaEncima = false;
                setText("JUGAR");
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(estaEncima ? hover : normal);
        g.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
        super.paintComponent(g);
    }
}


class CajaSuave extends JTextField {

    CajaSuave() {
        setFont(new Font("Arial", Font.PLAIN, 14));
        setBackground(Color.white);

        addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) { setBackground(new Color(240,255,240)); }
            public void focusLost(FocusEvent e) { setBackground(Color.white); }
        });
    }
}


class PanelRecoger extends JPanel implements ActionListener, KeyListener {

    Ventana v;
    Timer timer;

    Rectangle jugador = new Rectangle(230, 250, 35, 35);
    int circX = 0, circY = 0;

    Color colorJugador = Color.BLUE;

    Random rnd = new Random();
    int puntos = 0;

    PanelRecoger(Ventana v) {
        this.v = v;

        setFocusable(true);
        setBackground(new Color(200, 220, 255));
        setLayout(null);

        moverCirculo();

        timer = new Timer(40, this);
        timer.start();

        addKeyListener(this);
    }

    void moverCirculo() {
        circX = rnd.nextInt(460);
        circY = rnd.nextInt(230);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        Rectangle circulo = new Rectangle(circX, circY, 30, 30);

        if (jugador.intersects(circulo)) {
            puntos++;
            moverCirculo();

            
            colorJugador = new Color(rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        
        g.setColor(colorJugador);
        g.fillRect(jugador.x, jugador.y, jugador.width, jugador.height);

       
        g.setColor(Color.RED);
        g.fillOval(circX, circY, 30, 30);

        g.setColor(Color.BLACK);
        g.drawString("Puntos: " + puntos, 10, 300);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) jugador.x -= 10;
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) jugador.x += 10;
        if (e.getKeyCode() == KeyEvent.VK_UP) jugador.y -= 10;
        if (e.getKeyCode() == KeyEvent.VK_DOWN) jugador.y += 10;
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}
}
