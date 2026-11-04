"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state and flow.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game state, and coordinates
    interactions between game entities.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width: int = screen_width
        self.screen_height: int = screen_height
        
        # Initialize game entities
        self.ball: Ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle: Paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (8 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score: Score = Score()
        
        # Game state
        self.lives: int = 3
        self.running: bool = True

    def _handle_input(self) -> None:
        """
        Handle player input for paddle movement.
        
        In a real implementation, this would read keyboard/mouse input.
        For this exercise, we'll simulate input for testing purposes.
        """
        # This is a placeholder for actual input handling
        # In a full implementation, this would process pygame events
        pass

    def _update_game_state(self) -> None:
        """
        Update the game state including ball movement and collision detection.
        """
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        if self.ball.x <= self.ball.radius or self.ball.x >= self.screen_width - self.ball.radius:
            self.ball.dx = -self.ball.dx
        if self.ball.y <= self.ball.radius:
            self.ball.dy = -self.ball.dy
            
        # Check if ball is out of bounds (bottom of screen)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.dx = 2.0
            self.ball.dy = -2.0
            
        # Check paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_collision(self.ball, self.paddle)
            
        # Check brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if brick.alive and check_collision(self.ball, brick):
                handle_ball_collision(self.ball, brick)
                brick.destroy()
                bricks_to_remove.append(brick)
                self.score.update(10)
                
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
            
        # Check win condition
        if self.score.is_win(len([b for b in self.bricks if not b.alive]), len(self.bricks)):
            self.running = False

    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("win" or "lose")
        """
        while self.running and self.lives > 0:
            self._handle_input()
            self._update_game_state()
            
        # Determine final result
        if self.lives <= 0:
            return "lose"
        else:
            return "win"