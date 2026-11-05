"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop and coordinates all game entities
including the ball, paddle, bricks, and score.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, updates all entities, and handles
    the game loop and win/lose conditions.
    """

    def __init__(self) -> None:
        """Initialize the game with default entities and state."""
        # Initialize game entities
        self.ball = Ball(400, 300)
        self.paddle = Paddle(350, 550)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        for row in range(5):
            for col in range(10):
                brick = Brick(col * 80 + 35, row * 25 + 50)
                self.bricks.append(brick)
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = True
        self.game_won = False
        self.game_lost = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, updating all entities
        and checking for win/lose conditions.
        """
        while self.running:
            # Handle events (in a real implementation, this would process pygame events)
            # For this simplified version, we'll just update the game state
            
            # Update ball position
            self.ball.move()
            
            # Handle wall collisions
            self._handle_wall_collisions()
            
            # Handle paddle collision
            if check_collision(self.ball, self.paddle):
                self._handle_paddle_collision()
            
            # Handle brick collisions
            self._handle_brick_collisions()
            
            # Check win condition
            if all(not brick.alive for brick in self.bricks):
                self.game_won = True
                self.running = False
            
            # Check lose condition (ball falls below paddle)
            if self.ball.y > 600:
                self.game_lost = True
                self.running = False

    def _handle_wall_collisions(self) -> None:
        """Handle collisions with game walls."""
        # Left and right wall collisions
        if self.ball.x <= 0 or self.ball.x >= 800:
            self.ball.bounce(horizontal=True)
        
        # Top wall collision
        if self.ball.y <= 0:
            self.ball.bounce(vertical=True)

    def _handle_paddle_collision(self) -> None:
        """Handle collision with the paddle."""
        # Bounce the ball upward
        self.ball.bounce(vertical=True)
        
        # Add some horizontal movement based on where the ball hits the paddle
        # Calculate relative position of ball on paddle (between -1 and 1)
        paddle_center = self.paddle.x + self.paddle.width / 2
        relative_position = (self.ball.x - paddle_center) / (self.paddle.width / 2)
        
        # Adjust ball direction based on hit position
        self.ball.dx = relative_position * 5

    def _handle_brick_collisions(self) -> None:
        """Handle collisions with bricks."""
        # Check each brick for collision
        for brick in self.bricks:
            if brick.alive and check_brick_collision(self.ball, brick):
                # Mark brick as destroyed
                brick.destroy()
                
                # Update score
                self.score.update(10)
                
                # Bounce ball (simple vertical bounce)
                self.ball.bounce(vertical=True)
                break  # Only handle first collision per frame