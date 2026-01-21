Overview:

This codebase initializes a game of Sanguine complete
with implementation of the card, cell, color, model of
the game, deck builder, a view,
and tests to ensure the game of
Sanguine runs smoothly. The board game
Sanguine features a Red and a Blue player
that compete to place cards that will
influence certain cells on the grid. The
influence of the cells will then determine
the winner of the game. The data presented in
this assignment highlights the core of the game
Sanguine with rules and its enforcement, as well
as basic model representation.

A few key assumptions that are made within
the code are that:
- Players must take turns placing cards from their hand onto the board
- Each card has a pattern that will influence adjacent cells
- The game will end when players cannot make valid moves or after a certain amount of passes made
- Red player always starts first
- The board is always a rectangular grid with the same amount of rows and columns

Quick start:

In order to start, you just need to call the main function, and the code will do the rest.
You should pass in up to 5 arguments. You only are required to have the first one, the others
default if nothing is passed in. The first argument should be a string of the name of the deck
you want to use. The other 4 arguments are outlined in the Sanguine class, if you wish to add them.

Here is example code:
- String[] args = String[1];
- args[0] = "example.deck";
- Sanguine.main(args);

In addition to this, you will also be prompted to play moves until the game ends. You will be able
to see the board and the cards in your hand on each turn. You can either pass or place each turn.
The correct format for passing is just to write the word "pass". The correct format for placing
is to write "place" followed by the name of the card and the row and column you want to place it in.
It is important that each value is separated by a single space.

Ex: "place security 1 0"

Key components:

The class BasicCard initializes a Card using the Card interface. It holds
the name, value, cost, influence grid, and color of each player that has
claimed it. It also holds the row and column of the board that the card
has been placed in.

The class BasicCell initializes a Cell using the Cell interface. It
holds the amount of pawns on the cell, a card that's been placed on the Cell,
and the color of the player that is on the cell (if there is one).

The class BasicSanguine is the driving force of this codebase. It initializes
a model of Sanguine using the SanguineModel interface. It holds a blueDeck
and a redDeck, redDrawn and blueDrawn, a gameBoard grid that holds cells,
gameOn, current, passes, redPoints, and bluePoints, all of which check
and maintain the accurate status of the game as well as where both
players stand.

The abstract class DeckBuilder builds a deck out of any file with the
correctly formatted cards in the file. It reads through the file through
the path and will build each card based on where the scanner is in the
deck file.


Key subcomponents:

The key subcomponents in BasicCard include the parameters value, which
holds the value of a card, cost, which holds how much the card is priced,
name, which is the title of the card, influence, which holds the influence
grid, and playerColor, which holds the color of the player that owns
the card.

The key subcomponents in BasicCell include pawns, which represent the
pawns that are in play, playerColor, which is the color of the player
on the cell that they claimed, and placedCard, which represents the card
that has been placed on the cell.

The key subcomponents in BasicSanguine include:
- blueDeck and redDeck (both player decks)
- redDrawn and blueDrawn (the hands of both players)
- gameBoard (grid that holds cells)
- gameOn (checks if game is still going)
- current (checks the color of whose turn it is)
- passes (how many passes in a row it has been)
- redPoints and bluePoints (amount of points each player has)
- createBoard (creates a Sanguine board)
- placeCard (allows player to place card on board)
- setInfluence (checks through every cell in card's influence grid for influence)

The key subcomponents in DeckBuilder are path, card, and deck,
and these subcomponents look at the file through the path, scans the
file and allows it to be recreated into cards, then builds it into a deck.


Source organization:

Within the project's src folder, there are the main and the test
directories. The test directory contains the SanguineTester, which is
the class that tests the game by testing each individual class. Within
the main directory there is the sanguine module which is split into
the controller, which controls the game, and the model, which is the
model of the game. Within controller there is SanguineController
and SanguineTextualController, which initializes a controller that
holds both readable and appendable objects that represents the values
passed by the scanner and the textualView respectively. Within the
model module, we have the BasicCard class, the BasicCell class, the
BasicSanguine class, the Card and the Cell interface, the Color enum
class, the DeckBuilder abstract class, and the SanguineModel interface.

CHANGES FOR PART 2: 

In this assignment, we built strategies for an AI player in our game of
Sanguine. We also created a Graphical User Interface that creates a visual
view for users to interact with by clicking with their mouse on the grid, on
a card, or on the confirm or pass button to play the game. The new
classes we created and updated were the SanguineGUIController, the 
SanguineStubController, the SanguineTextualController, a few mock
classes, the ClickHandler, GUIView, AI Player, ReadOnlySanguineModel, 
and SanguineModel interfaces, the SanguineFrame, SanguinePanel,
and SanguineTextualView classes, and Player1 and SanguineTester classes.
All of these classes and interfaces were modified or built to create and/or 
test the graphical interface that the users will be able to interact with. In the
Card model, we added a two-string method called twoBoardString that only works for the 
cells on the board. 

SanguineGUIController: This class was an implementation of both ClickHandler and the SanguineController
interfaces, and it should be used for the last assignment, but it is currently not 
up to par and should be ignored for grading purposes. 

SanguineStubController: This class is an implementation of the interface ClickHandler
and is meant to print out the result if a user clicked either a card, a cell, or the pass
button. 

RecordMethodMock: This mock class is meant to record a transcript of all the method calls. 
It makes sure that the strategies check the coordinates in the proper order, and each method
records that it was called, call the real model, and return the real answer. 

ConfigurableMock: This mock class is meant to be configured to return specific predetermined 
values for move legality and scoring. It's used to test the AI strategies in very specified scenarios.
It verifies the strategy logic without completely setting up the game and verifies
the logic independently of the model.

AIPlayer: This is the interface of the AI player that decides the strategies and picks out one for
each turn, depending on which strategy works best for its play. 

Player1: This class is an implementation of AIPlayer that retrieves a new AI Player. It takes
in the model as it is, takes all strategies and outputs whichever strategy is most ideal for the
AI to use for its turn. 

ReadOnlySanguineModel: This is an interface for a SanguineModel that is implemented in 
BasicSanguine. This model only holds the methods that can read the model, not the methods
that can edit or modify it. It retrieves things such as points, if game is over, the cards drawn,
the board, and if the move input is legal. 

ClickHandler: This interface tracks the clicking for the Graphical User Interface. It
reads what card is clicked, reads what cell is clicked, reads if the pass key (which is SHIFT) was clicked,
and reads if the confirm key (which is ENTER) was clicked. 

GUIView: This is an interface for a view on the frame and the panel. It is implemented in JFrame, and
adds a mouse listener on the SanguinePanel to track clicks, a refresh method that repaints the interface
with whatever is clicked (card, cell, pass, or confirm), adds a key listener to track key clicks, and makes the interface
visible to the player. 

SanguineFrame: This class implements the GUIView interface and extends the JFrame class. It is meant to 
build a general view based on the JFrame for the player.

SanguinePanel: This class extends the JPanel to create a panel that edit's the board's user interface view. 
It draws the grid lines of the board and the squares for each cell, what is inside each cell (pawns, cards, nothing), 
the points at the end of each row for each player, the hand of each player, and draws the hand of whichever player's
turn it is. 


CHANGES FOR PART 3:

Note: (MAX DO THE NOTE)

In this assignment, we made a sizeable amount of changes to the controller, model, view,
and main classes. We added the SanguineFinalController and SanguinePlayerController for this 
assignment and deleted the Textual and Stub controllers. For the model, we added a PlayerActions interface, an 
enum called Humanity, a HumanPlayer implementation, an abstract class called AbstractAiPlayer, five new strategies, 
and a few methods to BasicSanguine, which is the model implementation. We also updated the view to implement
the JOptionFrame, and reframed it so that it could display notifications during specific times when a player would
interact with the GUI and pressed confirm (or enter). We also updated the main to take in new arguments that will
be specified later in this document, and displayed examples of the arguments in the configurations.

Controller Updates: We removed all previous controller implementations (Stub and TextualController), and replaced
them with two new controllers called the SanguineFinalController and the SanguinePlayerController.

SanguineFinalController: This controller takes in the arguments from the main class and creates a model based on these
arguments. It creates a controller for each player using the same model and runs through the turns for each controller
until the game finally ends. 

SanguinePlayerController: In this controller, there is one controller for each player, and this controls a player's turn
and then called in every turn by SanguineFinalController. It also creates a player
that is neither human nor AI (see model updates) and creates a view to be used for its player. 
This controller runs through a turn and displays notifications when they are needed and takes in inut from a player
for each move. If the player is human, the controller takes in the mouse and key handles and changes the
model in accordance, but if it AI, it takes in the string from AI implementation and turns it into paramaters
to play a move. Lastly, this controller constantly refreshes the view to show every move to both users/players.

Model Updates: For the model section of the assignment, we created a PlayerActions interface, 
an enum called Humanity, a HumanPlayer implementation, an abstract class AbstractAiPlayer, five Strategy 
extensions of the AbstractAiPlayer, and two new methods to the model implementation BasicSanguine.

PlayerActions: This interface holds the strategy decider, which decides a move for an AI player.

Humanity: This is an enumeration that dictates whether a user is HUMAN or AI.

HumanPlayer: This implementation is mostly empty because humans use the click-handler to make the moves, 
but it returns Humanity.HUMAN for getHumanity().

AbstractAiPlayer: This abstract class defines the 4 strategies an AI can use, and has an empty
strategy decider that is overridden by an extension. 

Strategy Classes: These 5 extensions of AbstractAiPlayer each uses the strategy it is named after. For 
example, strategy1 performs strategy 1, strategy2 performs strategy 2, etc. It is mostly used for initialization and 
deciding strategies except for strategy 5, which is the combined strategy option. Strategy 5 uses certain 
strategies depending on how the game is going at the moment.

BasicSanguine: The updates made in this model implementation is that instead of getDrawnCards(), which
returned the drawn cards on any given turn, we now have getRedDrawnCards() and getBlueDrawnCards() to make the
process simpler. 

View Updates: Though we did not add any new classes, we did add a new method called showMessageDialog that allowed
a notification complete with a message, message title, and type of message to appear whenever  
someone clicks confirm without selecting a cell, card, or both, if a player confirms an invalid
move, and if the player passed. It supplies this with an error or a warning message, but informational messages
such as if a player passed, if a player won, or whichever player's turn it is is also provided. 

Main Updates: The main class takes in new arguments, as outlined by the assignment. These new arguments include: 
- Int for number of rows on the board
- Int for number of columns on the board
- String for the name of ref player's deck
   - 70.deck holds 70 cards, which works for 7 rows and 10 columns
   - newalina.deck holds 35 cards, which works for 5 rows and 7 columns
   - Example.deck and alina.deck hold 15 cards each, which works for 3 rows and 5 columns
- String for the name of blue player's deck 
- String for the description of the red player
   - Either human or strategy1, strategy, strategy3, strategy4, or strategy5
     - The number of the strategy decides which strategy will be used, with 5 being the combined option
- String for the description of the blue player
- Examples of arguments: (5 7 newalina.deck newalina.deck human strategy3, 3 5 alina.deck example.deck strategy5
strategy1, 7 10 70.deck 70.deck human human)



