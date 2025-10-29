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
    public static int WIDTH = 600;
    public static int HEIGHT = 600;

    public void run(){
        SnakeGame game = new SnakeGame();
        JFrame frame = new JFrame("Snake");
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

class SnakeGame extends JPanel implements ActionListener, KeyListener {
    private static final int TILE_SIZE = 20;
    private static final int BOARD_WIDTH = 600 / TILE_SIZE;
    private static final int BOARD_HEIGHT = 600 / TILE_SIZE;
    
    private ArrayList<Point> snake;
    private Point food;
    private char direction = 'R'; // U, D, L, R
    private boolean gameOver = false;
    private Timer timer;
    private int score = 0;
    
    private Random random;

    public SnakeGame() {
        random = new Random();
        setPreferredSize(new Dimension(jv11.WIDTH, jv11.HEIGHT));
        setBackground(Color.BLACK);
        
        initializeGame();
        
        timer = new Timer(150, this);
        timer.start();
    }

    private void initializeGame() {
        snake = new ArrayList<>();
        // Начальная позиция змейки - 3 сегмента по центру
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        snake.add(new Point(BOARD_WIDTH / 2 - 1, BOARD_HEIGHT / 2));
        snake.add(new Point(BOARD_WIDTH / 2 - 2, BOARD_HEIGHT / 2));
        
        spawnFood();
        direction = 'R';
        gameOver = false;
        score = 0;
    }

    private void spawnFood() {
        int x, y;
        boolean onSnake;
        
        do {
            onSnake = false;
            x = random.nextInt(BOARD_WIDTH);
            y = random.nextInt(BOARD_HEIGHT);
            
            for (Point segment : snake) {
                if (segment.x == x && segment.y == y) {
                    onSnake = true;
                    break;
                }
            }
        } while (onSnake);
        
        food = new Point(x, y);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (gameOver) {
            drawGameOver(g);
        } else {
            drawSnake(g);
            drawFood(g);
            drawScore(g);
        }
    }

    private void drawSnake(Graphics g) {
        // Рисуем змейку
        for (int i = 0; i < snake.size(); i++) {
            Point segment = snake.get(i);
            
            if (i == 0) {
                g.setColor(Color.GREEN); // Голова змейки
            } else {
                g.setColor(new Color(0, 200, 0)); // Тело змейки
            }
            
            g.fillRect(segment.x * TILE_SIZE, segment.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            
            // Контур сегментов
            g.setColor(Color.DARK_GRAY);
            g.drawRect(segment.x * TILE_SIZE, segment.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(food.x * TILE_SIZE, food.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.WHITE);
        g.drawString("Exp: " + score, 10, 20);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.drawString("GAME OVER! Exp: " + score, jv11.WIDTH / 2 - 80, jv11.HEIGHT / 2 - 20);
        g.drawString("press SPASE", jv11.WIDTH / 2 - 120, jv11.HEIGHT / 2 + 20);
    }

    private void move() {
        if (gameOver) return;
        
        Point head = snake.get(0);
        Point newHead = new Point(head.x, head.y);
        
        switch (direction) {
            case 'U': newHead.y--; break;
            case 'D': newHead.y++; break;
            case 'L': newHead.x--; break;
            case 'R': newHead.x++; break;
        }
        
        // Проверка столкновения со стенами
        if (newHead.x < 0 || newHead.x >= BOARD_WIDTH || 
            newHead.y < 0 || newHead.y >= BOARD_HEIGHT) {
            gameOver = true;
            return;
        }
        
        // Проверка столкновения с собой
        for (Point segment : snake) {
            if (newHead.x == segment.x && newHead.y == segment.y) {
                gameOver = true;
                return;
            }
        }
        
        // Добавляем новую голову
        snake.add(0, newHead);
        
        // Проверка съедания еды
        if (newHead.x == food.x && newHead.y == food.y) {
            score += 10;
            spawnFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
    }

    // Методы KeyListener
    @Override
    public void keyPressed(KeyEvent e) {
        if (gameOver && e.getKeyCode() == KeyEvent.VK_SPACE) {
            initializeGame();
            timer.start();
            return;
        }
        
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                if (direction != 'D') direction = 'U';
                break;
            case KeyEvent.VK_DOWN:
                if (direction != 'U') direction = 'D';
                break;
            case KeyEvent.VK_LEFT:
                if (direction != 'R') direction = 'L';
                break;
            case KeyEvent.VK_RIGHT:
                if (direction != 'L') direction = 'R';
                break;
            case KeyEvent.VK_W:
                if (direction != 'D') direction = 'U';
                break;
            case KeyEvent.VK_S:
                if (direction != 'U') direction = 'D';
                break;
            case KeyEvent.VK_A:
                if (direction != 'R') direction = 'L';
                break;
            case KeyEvent.VK_D:
                if (direction != 'L') direction = 'R';
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    // Вспомогательный класс для координат
    private class Point {
        int x, y;
        
        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
}