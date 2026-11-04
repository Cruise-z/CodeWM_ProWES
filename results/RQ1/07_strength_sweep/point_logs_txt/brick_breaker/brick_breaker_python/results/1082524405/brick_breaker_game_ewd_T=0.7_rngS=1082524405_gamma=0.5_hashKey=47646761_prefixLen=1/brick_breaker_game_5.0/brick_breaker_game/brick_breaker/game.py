"""
Game orchestration module for the Brick Breaker game.

This module manages the overall game lifecycle, including initializing
game components, running the main game loop, and handling game states.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import detect_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game.
    
    This class handles the initialization of game components,
    the main game loop, and the coordination of game events.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game components
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 50, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create bricks
        self._create_bricks()

    def _create_bricks(self) -> None:
        """Create the initial set of bricks for the game."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick layout
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        # Create bricks in a grid pattern
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the continuous updating of game state,
        collision detection, and rendering.
        """
        # Game loop
        running = True
        while running:
            # Handle input (in a real implementation, this would come from pygame events)
            # For now, we'll simulate paddle movement
            
            # Update ball position
            self.ball.move()
            
            # Update paddle position (in a real implementation, this would come from user input)
            # For now, we'll simulate paddle movement
            
            # Check for collisions
            self._handle_collisions()
            
            # Check for win condition
            if self.score.is_win(len(self.bricks)):
                print("Congratulations! You've cleared all the bricks!")
                break
                
            # Check for lose condition (in a real implementation, this would check lives)
            # For now, we'll just break if ball goes below screen
            if self.ball.y > self.screen_height:
                print("Game Over! Ball went out of bounds.")
                break

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball and wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Ball and paddle collision
        if detect_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
            
        # Ball and brick collisions
        for brick in self.bricks[:]:  # Iterate over a copy to safely remove items
            if detect_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce('vertical')
                self.score.update(10)
                break  # Only handle first collision per frame for simplicity

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        This method resets the ball, paddle, bricks, and score.
        """
        # Reset ball position and speed
        self.ball.x = self.screen_width // 2
        self.ball.y = self.screen_height // 2
        self.ball.speed_x = 5.0
        self.ball.speed_y = -5.0
        
        # Reset paddle position
        self.paddle.x = self.screen_width // 2 - 50
        
        # Reset bricks
        self._create_bricks()
        
        # Reset score
        self.score.reset()