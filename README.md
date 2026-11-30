# Lab 6: GUI, collections and Unit Testing

**Course:** Adv. Object-Oriented Programming (CS-3331-002 CRN: 12518)  
**Team Members:**
- Andres Iglesias
- Diana Islava Rauda
- Pamela Herrera

---

## Project Overview

This project implements a Graphical User Interface (GUI) and Java Collections for the chess application. Users can select a chess piece, set its initial coordinates and color, and place the piece on an 8x8 chess board (with row and column labels for +10% extra credit). Then, the user enters a target position to verify whether the piece can move there:
- If the move is valid, the piece moves to the new position in the GUI.
- If the move is not valid, the piece keeps its position and an error message is displayed.

After each move attempt, the user may select one of three alternatives:
- **a)** Enter another target position (the piece moves to the new position if valid).
- **b)** Select another piece (clears the board first before placing the new piece, uses a combo box with chess piece names, and checks that the piece has not been selected before).
- **c)** Terminate the game.

The user cannot select the same piece twice (controlled using Java Collections).

---

## Constraints & Implementation Details

- **Reused Implementation:** Reuses the Lab 4 chess figures implementation (`Figure`, `IntFigure`, `Pawn`, `Rook`, `Knight`, `King`, `ChessBoard`, `LocationX`, `PieceColor`, `PieceName`).
- **Bishop Hierarchy:** Modified so `Bishop` also inherits/implements from `IntFigure`.
- **Queen Hierarchy:** Continues using `Rook` as its parent class while re-coding the diagonal behavior of `Bishop` inside `Queen`.
- **Single-Piece Movement Logic:** Moves one piece at a time (similar to Lab 2), without using the Lab 4 array movement logic.

---

## GUI & Back-End Requirements

- **Section A – Collections:** Uses a Java Collection variable of type `Set` to ensure no chess piece is used more than once.
- **Section A – GUI (Single User Interface):**
  - **2a:** Drop-down list (`JComboBox`) allowing the user to select a chess piece.
  - **2b:** Labels and edit boxes (`JTextField`) to request color, initial `X`, and initial `Y` positions, showing a dialog box if information is incorrect.
  - **2c:** Labels and edit boxes (`JTextField`) to request final `X` and `Y` positions, plus a button to verify input values and display the result (showing a dialog box with an error message if the piece cannot move to the destination).
- **Section B – UML & Deliverables:**
  - UML Diagrams (Use case diagram, Class diagram, STD)
  - Pseudocode
  - Java files for GUI

---

## Team Work Distribution (Java Implementation & GUI)


| Team Member | Assigned Module | Specific Responsibilities & Deliverables |
| :--- | :--- | :--- |
| **Member 1: Pamela Herrera** | **Back-End Hierarchy & Collections** | • Reuse Lab 4 chess figures (`Figure`, `IntFigure`, `Pawn`, `Rook`, `Knight`, `King`, `ChessBoard`, `LocationX`, `PieceColor`, `PieceName`).<br>• Modify `Bishop` so it implements `IntFigure` directly.<br>• Update `Queen` to keep `Rook` as parent and re-code the diagonal `Bishop` behavior inside `Queen`.<br>• Implement a Java Collection (`Set<PieceName>`) to ensure no chess piece is selected more than once.<br>• Implement single-piece movement validation (Lab 2 logic, removing the Lab 4 array loop). |
| **Member 2** | **GUI Layout & 8x8 Chess Board** | • Build the single main `JFrame` window containing sections 2a, 2b, and 2c in the same user interface.<br>• Render the 8x8 chess board with alternating colors and row (`1–8`) / column (`A–H`) labels (+10% extra credit).<br>• Create the drop-down list (`JComboBox`) with chess piece names (2a).<br>• Create labels and edit boxes (`JTextField`) for color, initial `(X, Y)`, and target `(X, Y)` positions (2b & 2c), plus action buttons.<br>• Implement helper methods to place, move, and clear pieces visually on the board. |
| **Member 3** | **Event Handling, Validations & Testing** | • Connect button `ActionListener` events to validate inputs and display dialog boxes (`JOptionPane`) for invalid color, coordinates, duplicate piece selection, or invalid moves.<br>• Implement the three post-move alternatives:<br>  - **a)** Test another target position.<br>  - **b)** Select another piece (clearing the board first and checking the `Set`).<br>  - **c)** Terminate the game.<br>• Create `Main.java` to launch the GUI, run full testing across all pieces, and package the final deliverable. |# lab6
