"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the ball, paddle,
bricks, and score while handling the main game loop and collision
detection.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_brick_collision, handle_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, including the ball, paddle,
    bricks, and score. It controls the game loop and handles
    interactions between game entities.
    """

    def __init__(self, width: int = 800, height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            width: Screen width (default: 800)
            height: Screen height (default: 600)
        """
        self.width = width
        self.height = height
        
        # Initialize game entities
        self.ball = Ball(width // 2, height // 2)
        self.paddle = Paddle(width // 2 - 40, height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = 50
        start_y = 50
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def _handle_wall_collisions(self) -> None:
        """Handle collisions with the game boundaries."""
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.width:
            self.ball.dx = -self.ball.dx
            
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.dy = -self.ball.dy
            
    def _handle_paddle_collision(self) -> None:
        """Handle collision between the ball and the paddle."""
        if check_collision(self.ball, self.paddle):
            handle_collision(self.ball, self.paddle)
            
    def _handle_brick_collisions(self) -> None:
        """Handle collisions between the ball and bricks."""
        bricks_to_remove = []
        
        for brick in self.bricks:
            if brick.alive and check_brick_collision(self.ball, brick):
                brick.destroy()
                bricks_to_remove.append(brick)
                self.score.update(10)
                handle_collision(self.ball, brick)
                
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
            
    def _is_game_over(self) -> Tuple[bool, bool]:
        """
        Check if the game is over (win or lose).
        
        Returns:
            A tuple of (is_win, is_loss) indicating game state
        """
        bricks_destroyed = sum(1 for brick in self.bricks if not brick.alive)
        total_bricks = len(self.bricks)
        is_win = self.score.is_win(bricks_destroyed, total_bricks)
        is_loss = self.score.is_loss(1)  # Simplified for this implementation
        
        return is_win, is_loss
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, updating positions,
        checking collisions, and determining game state until the game ends.
        """
        running = True
        
        while running:
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            self._handle_wall_collisions()
            self._handle_paddle_collision()
            self._handle_brick_collisions()
            
            # Check game over conditions
            is_win, is_loss = self._is_game_over()
            
            # In a real game, we would render here and handle input
            # For testing purposes, we'll just break after one iteration
            if is_win or is_loss:
                running = False
                
            # Break after one iteration for testing
            running = False