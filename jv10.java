import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class jv10 {
    public static int WIDTH = 600;
    public static int HEIGHT = 600;

    public void run(){
        TicTacToePanel gamePanel = new TicTacToePanel();
        JFrame frame = new JFrame("Крестики-нолики");
        frame.add(gamePanel);
        frame.setSize(jv10.WIDTH, jv10.HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args){
        jv10 game = new jv10();
        game.run();
    }
}

class TicTacToePanel extends JPanel {
    private static final int BOARD_SIZE = 3;
    private char[][] board = new char[BOARD_SIZE][BOARD_SIZE];
    private char currentPlayer = 'X';
    private boolean gameOver = false;
    private String message = "Ход: X";

    public TicTacToePanel() {
        initializeBoard();
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!gameOver) {
                    handleClick(e.getX(), e.getY());
                } else {
                    // Проверяем клик по кнопке "Новая игра"
                    int cellSize = Math.min(getWidth(), getHeight()) / BOARD_SIZE;
                    int buttonX = getWidth() / 2 - 50;
                    int buttonY = BOARD_SIZE * cellSize + 40;
                    int buttonWidth = 100;
                    int buttonHeight = 30;
                    
                    if (e.getX() >= buttonX && e.getX() <= buttonX + buttonWidth &&
                        e.getY() >= buttonY && e.getY() <= buttonY + buttonHeight) {
                        resetGame();
                    }
                }
            }
        });
    }

    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }

    private void handleClick(int mouseX, int mouseY) {
        int cellSize = Math.min(getWidth(), getHeight()) / BOARD_SIZE;
        int col = mouseX / cellSize;
        int row = mouseY / cellSize;

        if (col < BOARD_SIZE && row < BOARD_SIZE && board[row][col] == ' ') {
            board[row][col] = currentPlayer;
            
            if (checkWin(currentPlayer)) {
                gameOver = true;
                message = "Победил: " + currentPlayer + "!";
            } else if (isBoardFull()) {
                gameOver = true;
                message = "Ничья!";
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                message = "Ход: " + currentPlayer;
            }
            repaint();
        }
    }

    private boolean checkWin(char player) {
        // Проверка строк и столбцов
        for (int i = 0; i < BOARD_SIZE; i++) {
            if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                (board[0][i] == player && board[1][i] == player && board[2][i] == player)) {
                return true;
            }
        }
        
        // Проверка диагоналей
        if ((board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
            (board[0][2] == player && board[1][1] == player && board[2][0] == player)) {
            return true;
        }
        
        return false;
    }

    private boolean isBoardFull() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Фон
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, getWidth(), getHeight());
        
        int cellSize = Math.min(getWidth(), getHeight()) / BOARD_SIZE;
        
        // Рисуем сетку
        g.setColor(Color.BLACK);
        for (int i = 1; i < BOARD_SIZE; i++) {
            // Вертикальные линии
            g.drawLine(i * cellSize, 0, i * cellSize, BOARD_SIZE * cellSize);
            // Горизонтальные линии
            g.drawLine(0, i * cellSize, BOARD_SIZE * cellSize, i * cellSize);
        }
        
        // Рисуем крестики и нолики
        g.setFont(new Font("Arial", Font.BOLD, cellSize / 2));
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int x = col * cellSize + cellSize / 4;
                int y = row * cellSize + cellSize * 3 / 4;
                
                if (board[row][col] == 'X') {
                    g.setColor(Color.RED);
                    g.drawString("X", x, y);
                } else if (board[row][col] == 'O') {
                    g.setColor(Color.BLUE);
                    g.drawString("O", x, y);
                }
            }
        }
        
        // Отображаем сообщение
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString(message, 10, BOARD_SIZE * cellSize + 30);
        
        // Кнопка перезапуска
        if (gameOver) {
            g.setColor(Color.GREEN);
            g.fillRect(getWidth() / 2 - 50, BOARD_SIZE * cellSize + 40, 100, 30);
            g.setColor(Color.BLACK);
            g.drawString("Новая игра", getWidth() / 2 - 40, BOARD_SIZE * cellSize + 60);
        }
    }

    private void resetGame() {
        initializeBoard();
        currentPlayer = 'X';
        gameOver = false;
        message = "Ход: X";
        repaint();
    }
}