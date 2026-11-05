"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates the game entities,
and handles the overall game state and flow.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_bricks_collision, check_wall_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game state, and handles
    interactions between game entities.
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
        """Create the initial set of bricks at the top of the screen."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
    
    def _handle_collisions(self) -> None:
        """Handle all collision events in the game."""
        # Check wall collisions
        left_collision, right_collision, top_collision, bottom_collision = check_wall_collision(
            self.ball, self.screen_width, self.screen_height
        )
        
        # Handle wall collisions
        if left_collision or right_collision:
            self.ball.dx = -self.ball.dx
        if top_collision:
            self.ball.dy = -self.ball.dy
        if bottom_collision:
            # Game over condition - ball fell below screen
            return
        
        # Check paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.dy = -abs(self.ball.dy)  # Ensure ball goes upward
            
        # Check brick collisions
        collided_brick = check_bricks_collision(self.ball, self.bricks)
        if collided_brick:
            # Destroy the brick
            collided_brick.destroy()
            
            # Update score
            self.score.update(10)
            
            # Reverse ball direction
            self.ball.dy = -self.ball.dy
    
    def _update_game_state(self) -> None:
        """Update the game state for the current frame."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
    
    def _check_game_over(self) -> Tuple[bool, bool]:
        """
        Check if the game is over (win or lose).
        
        Returns:
            Tuple of (is_win, is_lose) indicating game state
        """
        # Check win condition
        total_bricks = len(self.bricks)
        destroyed_bricks = sum(1 for brick in self.bricks if not brick.alive)
        is_win = self.score.is_win(total_bricks, destroyed_bricks)
        
        # Check lose condition
        is_lose = self.score.is_lose(self.ball.y, self.screen_height)
        
        return is_win, is_lose
    
    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the game result ("win" or "lose")
        """
        # Main game loop
        while True:
            # Update game state
            self._update_game_state()
            
            # Check if game is over
            is_win, is_lose = self._check_game_over()
            
            # Exit loop if game is over
            if is_win or is_lose:
                break
        
        # Return result
        if is_win:
            return "win"
        else:
            return "lose"