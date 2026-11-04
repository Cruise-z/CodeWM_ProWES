"""
Game lifecycle orchestration for the Brick Breaker game.

This module defines the main Game class which orchestrates the game's
lifecycle, including initialization, main game loop, and updating game state.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, ball_paddle_collision, ball_brick_collision
from .score import Score


class Game:
    """Main game class that orchestrates the Brick Breaker game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize a new Game instance.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 50, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Game state
        self.running = False
        self.lives = 3
        self.max_lives = 3

    def _initialize_bricks(self) -> None:
        """Initialize the bricks at the top of the screen."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and runs the game loop until
        the game is exited or the player wins/loses.
        """
        self.running = True
        self._reset_game_state()
        
        while self.running:
            self._handle_events()
            self._update_game_state()
            self._render()
            
            # Check win condition
            if self.score.is_win(
                len([b for b in self.bricks if b.destroyed]), 
                len(self.bricks)
            ):
                print("Congratulations! You won!")
                break
                
            # Check loss condition
            if self.lives <= 0:
                print("Game Over! You lost.")
                break

    def _reset_game_state(self) -> None:
        """Reset the game state for a new game."""
        # Reset ball position and velocity
        self.ball.x = self.screen_width // 2
        self.ball.y = self.screen_height // 2
        self.ball.velocity_x = 3.0
        self.ball.velocity_y = -3.0
        
        # Reset paddle position
        self.paddle.x = self.screen_width // 2 - 50
        
        # Reset bricks
        for brick in self.bricks:
            brick.destroyed = False
            
        # Reset score and lives
        self.score.points = 0
        self.lives = self.max_lives

    def _handle_events(self) -> None:
        """
        Handle game events (keyboard input, etc.).
        
        In this implementation, we're assuming keyboard input handling
        would be done by pygame or similar framework elsewhere.
        """
        pass

    def _update_game_state(self) -> None:
        """
        Update the game state including positions, collisions, and scores.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real implementation, this would be driven by input)
        # For now, we'll simulate simple automatic paddle movement
        self._auto_move_paddle()
        
        # Check collisions
        self._check_collisions()
        
        # Check if ball is out of bounds (lose a life)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.velocity_x = 3.0
            self.ball.velocity_y = -3.0

    def _auto_move_paddle(self) -> None:
        """
        Simple automatic paddle movement for demonstration purposes.
        In a real game, this would be controlled by user input.
        """
        # Move paddle towards the ball's x position
        if self.ball.x < self.paddle.x + self.paddle.width / 2:
            self.paddle.move(-1)
        elif self.ball.x > self.paddle.x + self.paddle.width / 2:
            self.paddle.move(1)
            
        # Keep paddle within screen bounds
        if self.paddle.x < 0:
            self.paddle.x = 0
        if self.paddle.x + self.paddle.width > self.screen_width:
            self.paddle.x = self.screen_width - self.paddle.width

    def _check_collisions(self) -> None:
        """
        Check for collisions between the ball and other game entities.
        """
        # Check ball-paddle collision
        if ball_paddle_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
            
        # Check ball-brick collisions
        for brick in self.bricks:
            if not brick.destroyed and ball_brick_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce(vertical=True)
                self.score.update(10)

    def _render(self) -> None:
        """
        Render the game state (in a real implementation, this would draw to screen).
        
        This is a placeholder method for rendering logic.
        """
        pass