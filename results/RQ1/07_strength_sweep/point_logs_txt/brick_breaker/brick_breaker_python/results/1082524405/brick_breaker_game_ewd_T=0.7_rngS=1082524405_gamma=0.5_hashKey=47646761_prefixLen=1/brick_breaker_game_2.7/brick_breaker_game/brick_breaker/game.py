"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the overall game flow, including initialization,
main game loop, and coordination between game entities.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, coordinates interactions between
    game entities, and controls the main game loop.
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
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create initial bricks
        self._create_bricks()
    
    def _create_bricks(self) -> None:
        """Create the initial set of bricks for the game."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick layout parameters
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the bricks
        total_width = cols * (brick_width + brick_padding) - brick_padding
        start_x = (self.screen_width - total_width) // 2
        start_y = 50
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the continuous updating of game state,
        collision detection, and rendering (in a real implementation).
        """
        # In a full implementation, this would contain the main game loop
        # For now, we'll just simulate basic operations
        
        # Example of how game logic would be structured:
        # while not self._is_game_over():
        #     self._handle_input()
        #     self._update_game_state()
        #     self._render()
        
        pass
    
    def _handle_input(self) -> None:
        """
        Process player input (not implemented in this simplified version).
        
        In a full implementation, this would handle keyboard/mouse input
        to control the paddle.
        """
        pass
    
    def _update_game_state(self) -> None:
        """
        Update the state of all game entities.
        
        This includes moving the ball, checking collisions, and updating score.
        """
        # Move the ball
        self.ball.move()
        
        # Check for collisions with paddle
        if check_collision(self.ball, self.paddle):
            handle_collision(self.ball, self.paddle)
        
        # Check for collisions with bricks
        for brick in self.bricks:
            if check_collision(self.ball, brick):
                handle_collision(self.ball, brick)
                # Update score when brick is destroyed
                self.score.update(10)
                break  # Only handle first collision per frame
    
    def _is_game_over(self) -> bool:
        """
        Check if the game has ended (win or loss condition).
        
        Returns:
            True if game is over, False otherwise
        """
        # Check for win condition
        total_bricks = len(self.bricks)
        destroyed_bricks = sum(1 for brick in self.bricks if not brick.exists)
        if self.score.is_win(total_bricks, destroyed_bricks):
            return True
        
        # Check for loss condition
        if self.score.is_loss(self.ball.y, self.screen_height):
            return True
        
        return False
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        
        This resets the ball position, paddle position, bricks, and score.
        """
        # Reset ball position
        self.ball.x = self.screen_width // 2
        self.ball.y = self.screen_height // 2
        
        # Reset ball velocity
        self.ball.velocity_x = 5.0
        self.ball.velocity_y = -5.0
        
        # Reset paddle position
        self.paddle.x = self.screen_width // 2 - 40
        
        # Reset bricks
        self._create_bricks()
        
        # Reset score
        self.score = Score()