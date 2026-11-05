"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete game experience.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, get_collision_direction
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score, and controls the main game loop.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800.0)
            screen_height: Height of the game screen (default: 600.0)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2
        )
        
        self.paddle = Paddle(
            x=screen_width / 2 - 40,
            y=screen_height - 30
        )
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = brick_padding
        start_y = 50.0
        
        for row in range(10):
            for col in range(8):
                brick_x = start_x + col * (brick_width + brick_padding)
                brick_y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(brick_x, brick_y))
        
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and runs the game loop until
        the game ends (either win or loss).
        """
        self.running = True
        
        while self.running:
            # In a real implementation, this would handle events, update state,
            # and render graphics. For this exercise, we'll focus on the core logic.
            
            # Update ball position
            self.ball.move()
            
            # Check collisions with walls
            self._handle_wall_collisions()
            
            # Check collisions with paddle
            self._handle_paddle_collision()
            
            # Check collisions with bricks
            self._handle_brick_collisions()
            
            # Check win condition
            if self.score.is_win():
                self.running = False
                
            # Check loss condition (ball falls below paddle)
            if self.ball.y > self.screen_height:
                self.running = False

    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with the game boundaries (walls).
        """
        # Left and right wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
            
        # Top wall collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')

    def _handle_paddle_collision(self) -> None:
        """
        Handle collision between the ball and the paddle.
        """
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        if check_collision(ball_rect, paddle_rect):
            # Determine collision direction and bounce appropriately
            collision_dir = get_collision_direction(ball_rect, paddle_rect)
            self.ball.bounce(collision_dir)

    def _handle_brick_collisions(self) -> None:
        """
        Handle collisions between the ball and bricks.
        """
        ball_rect = self.ball.get_rect()
        
        # Check each brick for collision
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                
                if check_collision(ball_rect, brick_rect):
                    # Destroy the brick
                    if brick.destroy():
                        # Update score
                        self.score.update(brick.points)
                    
                    # Determine collision direction and bounce appropriately
                    collision_dir = get_collision_direction(ball_rect, brick_rect)
                    self.ball.bounce(collision_dir)
                    break  # Only process one collision per frame