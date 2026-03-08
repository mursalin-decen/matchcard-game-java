import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class MatchCards {
    public class Card{
        String cardName;
        ImageIcon cardImageIcon;
        Card(String cardName, ImageIcon cardImageIcon){

            this.cardName = cardName;
            this.cardImageIcon = cardImageIcon;
        }
        public String toString(){
            return cardName;
        }
    }

    String [] cardList ={"darkness","double", "fairy","fighting", "fire",
     "grass", "lightning", "metal","psychic","water"};

     int rows = 4;
     int columns =5;
     int cardWidth = 120;
     int cardHight = 158;
    ArrayList<Card>cardSet;
    ImageIcon cardBackImageIcon;

// game Window
int boardWidth = columns* cardWidth; // 5*128= 640px
int boardHeight = rows * cardHight; // 4*90 = 360px

JFrame frame = new JFrame("Memory Card Game");
JLabel textLabel = new JLabel();
JPanel textPanel = new JPanel();
JPanel boardPanel = new JPanel();
JPanel restartGamPanel = new JPanel();
JButton restartButton = new JButton();

int errorCount = 0;
ArrayList<JButton> board;
Timer hideCardTimer;
boolean gameReady = false;
JButton card1Selected;
JButton card2Selected;

    //contructor
    public MatchCards(){
        setupCards();
        shuffleCards();
        //frame.setVisible(true);
        frame.setLayout(new BorderLayout());
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        textLabel.setFont(new Font("Arial" , Font.PLAIN, 20));
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setText("Errors: " +Integer.toString(errorCount));
        textLabel.setPreferredSize(new Dimension(boardWidth, 30));
        textPanel.add(textLabel);
        frame.add(textPanel, BorderLayout.NORTH);

        //card game board
        board = new ArrayList<JButton>();
        boardPanel.setLayout(new GridLayout(rows, columns));
        for (int i=0; i<cardSet.size(); i++){
            JButton tile = new JButton();
            tile.setPreferredSize(new Dimension(cardWidth, cardHight));
            tile.setOpaque(true);
            tile.setIcon(cardSet.get(i).cardImageIcon);
            tile.setFocusable(false);
            tile.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e){
                    if(!gameReady){
                        return;
                    }
                    JButton tile = (JButton) e.getSource();
                    if(tile.getIcon()== cardBackImageIcon){
                        if(card1Selected == null){
                            card1Selected = tile;
                            int index = board.indexOf(card1Selected);
                            card1Selected.setIcon(cardSet.get(index).cardImageIcon);
                        }
                        else if (card2Selected == null){
                            card2Selected = tile;
                            int index = board.indexOf(card2Selected);
                            card2Selected.setIcon(cardSet.get(index).cardImageIcon);

                            if ( card1Selected.getIcon() != card2Selected.getIcon()){
                                errorCount +=1;
                                textLabel.setText("Errors: "+Integer.toString(errorCount));
                                hideCardTimer.start();
                            }
                            else{
                                card1Selected = null;
                                card2Selected = null;
                            }
                        }
                    }
                }
            });
            board.add(tile);
            boardPanel.add(tile);

        }
        frame.add(boardPanel);

        //restart game button
        restartButton.setFont(new Font("Arial", Font.PLAIN, 16));
        restartButton.setText("Restart Game");
        restartButton.setPreferredSize(new Dimension(boardWidth, 30));
        restartButton.setFocusable(false);
        restartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                if(!gameReady){
                    return;
                }

                gameReady = false;
                card1Selected = null;
                card2Selected = null;
                shuffleCards();;

                // re assign buttons with new Cards
                for ( int i=0; i <board.size(); i++){
                    board.get(i).setIcon(cardSet.get(i).cardImageIcon);
                }
                errorCount = 0;
                textLabel.setText("Errors: "+Integer.toString(errorCount));
                hideCardTimer.start();
            }
        });
        restartGamPanel.add(restartButton);
        frame.add(restartGamPanel, BorderLayout.SOUTH);

        frame.pack();
        frame.setVisible(true);

        // strat game
        hideCardTimer= new Timer(1500, new ActionListener() {
            
            @Override
            public void actionPerformed(ActionEvent e){
                hideCards();
            }
        });
        hideCardTimer.setRepeats(false);
        hideCardTimer.start();
    }
    
    public void setupCards(){
        cardSet= new ArrayList<Card>();
        for (String cardName : cardList){
            // load each card image
            Image cardImg = new ImageIcon(getClass().getResource("./img/" + cardName + ".jpg")).getImage();
            ImageIcon cardImageIcon = new ImageIcon(cardImg.getScaledInstance(cardWidth, cardHight, java.awt.Image.SCALE_SMOOTH));
      //creat card object and add to cardset
      Card card = new Card (cardName, cardImageIcon);
      cardSet.add(card);
        }
        cardSet.addAll(cardSet);

        //load the back card Image
        Image cardBackImg = new ImageIcon(getClass().getResource("./img/back.jpg")).getImage();
        cardBackImageIcon = new ImageIcon(cardBackImg.getScaledInstance(cardWidth, cardHight, java.awt.Image.SCALE_SMOOTH));

    }
    
    public void shuffleCards(){
        System.out.println(cardSet);
        //shuffle
        for(int i =0 ; i< cardSet.size(); i++){
            int j = (int) ( Math.random() * cardSet.size()); 
            // swap
            Card temp = cardSet.get(i);
            cardSet.set(i, cardSet.get(j));
            cardSet.set(j, temp);

        }
        System.out.println(cardSet);
    }

    void hideCards(){
        if(gameReady &&card1Selected!=null && card2Selected !=null){
            card1Selected.setIcon(cardBackImageIcon);
            card1Selected = null;
            card2Selected.setIcon(cardBackImageIcon);
            card2Selected = null;
        }
        else{ // flip all cards dwon
            for ( int i=0; i< board.size(); i++){
            board.get(i).setIcon(cardBackImageIcon);
        }
        gameReady = true;
        }
        
    }
}
