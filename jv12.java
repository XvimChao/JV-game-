import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Random;

public class jv11 {
    public static int WIDTH = 800;
    public static int HEIGHT = 600;

    public void run(){
        FlappyBird game = new FlappyBird();
        JFrame frame = new JFrame("Flappy Bird");
        frame.add(game);
        frame.setSize(jv11.WIDTH, jv11.HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        
        frame.addKeyListener(game);
        frame.setFocusable(true);
    }

    public static void main(String[] args){
        jv11 game = new jv11();
        game.run();
    }
}

class FlappyBird extends JPanel implements ActionListener, KeyListener {
    private static final int TILE_SIZE = 30;
    private static final int COLS = jv11.WIDTH / TILE_SIZE;
    private static final int ROWS = jv11.HEIGHT / TILE_SIZE;
    
    // Птичка (пиксельные координаты вместо клеточных)
    private float birdX = 100;
    private float birdY = jv11.HEIGHT / 2;
    private float birdVelocity = 0;
    private final float GRAVITY = 0.3f; // Уменьшенная гравитация
    private final float JUMP_STRENGTH = -6f; // Усиленный прыжок
    private final int BIRD_SIZE = 25; // Размер птички
    
    // Препятствия
    private ArrayList<Pipe> pipes;
    private int pipeSpawnTimer = 0;
    private final int PIPE_SPAWN_RATE = 100; // Реже появляются трубы
    
    // Игровые переменные
    private boolean gameOver = false;
    private boolean gameStarted = false;
    private int score = 0;
    private Timer timer;
    private Random random;

    public FlappyBird() {
        random = new Random();
        setPreferredSize(new Dimension(jv11.WIDTH, jv11.HEIGHT));
        setBackground(new Color(135, 206, 235));
        
        pipes = new ArrayList<>();
        
        timer = new Timer(16, this); // ~60 FPS для плавности
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        drawBackground(g);
        drawPipes(g);
        drawBird(g);
        drawScore(g);
        
        if (!gameStarted) {
            drawStartScreen(g);
        } else if (gameOver) {
            drawGameOver(g);
        }
    }

    private void drawBackground(Graphics g) {
        // Небо
        g.setColor(new Color(135, 206, 235));
        g.fillRect(0, 0, jv11.WIDTH, jv11.HEIGHT);
        
        // Земля
        g.setColor(new Color(34, 139, 34));
        g.fillRect(0, jv11.HEIGHT - TILE_SIZE * 2, jv11.WIDTH, TILE_SIZE * 2);
        
        // Облака (декорация)
        g.setColor(Color.WHITE);
        g.fillOval(100, 80, 60, 30);
        g.fillOval(400, 120, 70, 35);
        g.fillOval(600, 60, 50, 25);
    }

    private void drawBird(Graphics g) {
        // Тело птички (более детализированное)
        g.setColor(Color.YELLOW);
        g.fillOval((int)birdX, (int)birdY, BIRD_SIZE, BIRD_SIZE);
        
        // Крыло (анимированное)
        g.setColor(Color.ORANGE);
        int wingOffset = (int)(Math.sin(System.currentTimeMillis() * 0.01) * 3);
        g.fillOval((int)birdX - 5, (int)birdY + 8 + wingOffset, 15, 10);
        
        // Глаз
        g.setColor(Color.BLACK);
        g.fillOval((int)birdX + 15, (int)birdY + 8, 6, 6);
        
        // Клюв
        g.setColor(Color.ORANGE);
        int[] xPoints = {(int)birdX + BIRD_SIZE, (int)birdX + BIRD_SIZE + 8, (int)birdX + BIRD_SIZE};
        int[] yPoints = {(int)birdY + 10, (int)birdY + 13, (int)birdY + 16};
        g.fillPolygon(xPoints, yPoints, 3);
    }

    private void drawPipes(Graphics g) {
        for (Pipe pipe : pipes) {
            // Верхняя труба
            g.setColor(new Color(0, 180, 0));
            g.fillRect(pipe.x, 0, pipe.width, pipe.topHeight);
            
            // Нижняя труба
            g.fillRect(pipe.x, pipe.topHeight + pipe.gapHeight, 
                      pipe.width, jv11.HEIGHT - pipe.topHeight - pipe.gapHeight);
            
            // Шляпки труб
            g.setColor(new Color(0, 140, 0));
            g.fillRect(pipe.x - 3, pipe.topHeight - 15, pipe.width + 6, 15);
            g.fillRect(pipe.x - 3, pipe.topHeight + pipe.gapHeight, pipe.width + 6, 15);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(g.getFont().deriveFont(20f));
        g.drawString("Score: " + score, 20, 30);
    }

    private void drawStartScreen(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(g.getFont().deriveFont(30f));
        g.drawString("FLAPPY BIRD", jv11.WIDTH / 2 - 100, jv11.HEIGHT / 2 - 50);
        g.setFont(g.getFont().deriveFont(15f));
        g.drawString("Spase", jv11.WIDTH / 2 - 120, jv11.HEIGHT / 2);
        g.drawString("ПРОБЕЛ - подняться вверх", jv11.WIDTH / 2 - 100, jv11.HEIGHT / 2 + 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(g.getFont().deriveFont(30f));
        g.drawString("GAME OVER!", jv11.WIDTH / 2 - 120, jv11.HEIGHT / 2 - 50);
        g.drawString("Score: " + score, jv11.WIDTH / 2 - 50, jv11.HEIGHT / 2);
        g.setFont(g.getFont().deriveFont(15f));
        g.drawString("Нажмите ПРОБЕЛ для новой игры", jv11.WIDTH / 2 - 120, jv11.HEIGHT / 2 + 50);
    }

    private void updateGame() {
        if (!gameStarted || gameOver) return;
        
        // Плавная физика
        birdVelocity += GRAVITY;
        birdY += birdVelocity;
        
        // Ограничение максимальной скорости падения
        if (birdVelocity > 8) {
            birdVelocity = 8;
        }
        
        // Спавн труб
        pipeSpawnTimer++;
        if (pipeSpawnTimer >= PIPE_SPAWN_RATE) {
            spawnPipe();
            pipeSpawnTimer = 0;
        }
        
        // Движение труб
        for (int i = pipes.size() - 1; i >= 0; i--) {
            Pipe pipe = pipes.get(i);
            pipe.x -= 3; // Медленное движение труб
            
            // Удаление труб за экраном
            if (pipe.x + pipe.width < 0) {
                pipes.remove(i);
                score++;
            }
            
            // Проверка столкновений
            if (checkCollision(pipe)) {
                gameOver = true;
            }
        }
        
        // Проверка границ (пол и потолок)
        if (birdY < 0) {
            birdY = 0;
            birdVelocity = 0;
        }
        if (birdY > jv11.HEIGHT - BIRD_SIZE - TILE_SIZE * 2) {
            birdY = jv11.HEIGHT - BIRD_SIZE - TILE_SIZE * 2;
            gameOver = true;
        }
    }

    private void spawnPipe() {
        int gapHeight = 100; // Размер прохода
        int minTopHeight = 50;
        int maxTopHeight = jv11.HEIGHT - gapHeight - minTopHeight - 100;
        int topHeight = random.nextInt(maxTopHeight - minTopHeight) + minTopHeight;
        
        pipes.add(new Pipe(jv11.WIDTH, topHeight, gapHeight, 60));
    }

    private boolean checkCollision(Pipe pipe) {
        // Прямоугольник птички
        int birdRight = (int)birdX + BIRD_SIZE;
        int birdBottom = (int)birdY + BIRD_SIZE;
        
        // Проверка столкновения с верхней трубой
        if (birdRight > pipe.x && birdX < pipe.x + pipe.width) {
            if (birdY < pipe.topHeight) {
                return true;
            }
        }
        
        // Проверка столкновения с нижней трубой
        if (birdRight > pipe.x && birdX < pipe.x + pipe.width) {
            if (birdBottom > pipe.topHeight + pipe.gapHeight) {
                return true;
            }
        }
        
        return false;
    }

    private void resetGame() {
        birdY = jv11.HEIGHT / 2;
        birdVelocity = 0;
        pipes.clear();
        score = 0;
        pipeSpawnTimer = 0;
        gameOver = false;
        gameStarted = true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    // Методы KeyListener
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            if (!gameStarted) {
                gameStarted = true;
                resetGame();
            } else if (gameOver) {
                resetGame();
            } else {
                birdVelocity = JUMP_STRENGTH;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    // Класс для труб
    private class Pipe {
        int x;
        int topHeight;
        int gapHeight;
        int width;
        
        Pipe(int x, int topHeight, int gapHeight, int width) {
            this.x = x;
            this.topHeight = topHeight;
            this.gapHeight = gapHeight;
            this.width = width;
        }
    }
}