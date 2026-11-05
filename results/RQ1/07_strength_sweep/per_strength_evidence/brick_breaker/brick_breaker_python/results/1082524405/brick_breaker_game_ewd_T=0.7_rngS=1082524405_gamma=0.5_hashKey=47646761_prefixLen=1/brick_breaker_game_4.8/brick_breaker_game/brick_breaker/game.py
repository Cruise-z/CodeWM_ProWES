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
            # Handle events (in a real implementation, this would process pygame events)
            # For now, we'll simulate the basic game flow
            
            # Update ball position
            self.ball.move()
            
            # Update paddle position (in a real implementation, this would respond to input)
            # For now, we'll just keep the paddle static
            
            # Check for collisions
            self._handle_collisions()
            
            # Check for win condition
            if self.score.is_win(len(self.bricks)):
                print("Congratulations! You've won!")
                break
            
            # In a real implementation, this would check for lose conditions
            # For now, we'll just continue until win
            
            # Simulate frame rate limiting
            # In a real implementation, this would be handled by pygame clock
            
            # Break after some iterations to prevent infinite loop in this simplified version
            # This simulates a single frame of gameplay for testing purposes
            break

    def _handle_collisions(self) -> None:
        """
        Handle all collision events in the game.
        
        This method checks for collisions between the ball and other game objects
        and responds appropriately.
        """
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
            if detect_collision(self.ball, brick) and brick.exists:
                brick.destroy()
                self.ball.bounce('vertical')
                self.score.update(10)
                break  # Only handle one collision per frame for simplicity

    def get_game_state(self) -> Tuple[List[Brick], Ball, Paddle, Score]:
        """
        Get the current game state.
        
        Returns:
            A tuple containing the current bricks, ball, paddle, and score
        """
        return (self.bricks, self.ball, self.paddle, self.score)