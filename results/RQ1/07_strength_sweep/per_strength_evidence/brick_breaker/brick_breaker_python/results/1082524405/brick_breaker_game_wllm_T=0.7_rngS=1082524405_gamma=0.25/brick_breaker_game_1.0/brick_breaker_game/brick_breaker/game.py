"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score objects to create the complete game experience.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_paddle_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score. It controls the game loop and handles interactions between
    game entities.
    """
    
    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen (default: 800.0)
            screen_height: Height of the game screen (default: 600.0)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2, screen_height - 50)
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        brick_offset_x = 50.0
        brick_offset_y = 50.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score()
        
        # Set initial ball velocity
        self.ball.velocity_x = 4.0
        self.ball.velocity_y = -4.0

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method continuously updates the game state and handles
        collisions until the game ends.
        """
        # Simple game loop - in a real implementation this would use pygame
        # to handle events, timing, and rendering
        running = True
        
        while running:
            # Update ball position
            self.ball.move()
            
            # Handle wall collisions
            self._handle_wall_collisions()
            
            # Handle paddle collision
            self._handle_paddle_collision()
            
            # Handle brick collisions
            self._handle_brick_collisions()
            
            # Check win condition
            if self.score.is_win(len(self.bricks), 
                                sum(1 for brick in self.bricks if not brick.exists)):
                print("Congratulations! You won!")
                running = False
            
            # Check loss condition
            if self.score.is_loss(self.ball.y, self.screen_height):
                print("Game Over! You lost.")
                running = False

    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with screen walls.
        
        This method checks if the ball hits the left, right, or top walls
        and reverses the appropriate velocity component.
        """
        # Left wall collision
        if self.ball.x - self.ball.radius <= 0:
            self.ball.bounce(horizontal=True)
            self.ball.x = self.ball.radius  # Prevent sticking to wall
            
        # Right wall collision
        if self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
            self.ball.x = self.screen_width - self.ball.radius  # Prevent sticking to wall
            
        # Top wall collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            self.ball.y = self.ball.radius  # Prevent sticking to wall

    def _handle_paddle_collision(self) -> None:
        """
        Handle collision with the paddle.
        
        This method checks if the ball hits the paddle and bounces it
        appropriately, adjusting the bounce angle based on where it hits.
        """
        if check_paddle_collision(self.ball, self.paddle):
            # Calculate bounce angle based on where the ball hits the paddle
            paddle_center = self.paddle.x + self.paddle.width / 2
            ball_center = self.ball.x
            
            # Determine hit position relative to paddle center (-1 to 1)
            hit_position = (ball_center - paddle_center) / (self.paddle.width / 2)
            
            # Adjust bounce angle based on hit position
            self.ball.velocity_x = 8.0 * hit_position  # Horizontal velocity based on hit position
            self.ball.velocity_y = -abs(self.ball.velocity_y)  # Always bounce upward
            
            # Ensure ball doesn't stick to paddle
            self.ball.y = self.paddle.y - self.ball.radius

    def _handle_brick_collisions(self) -> None:
        """
        Handle collisions with bricks.
        
        This method checks for collisions between the ball and bricks,
        destroys hit bricks, and updates the score accordingly.
        """
        # Check each brick for collision
        for brick in self.bricks:
            if brick.exists and check_collision(self.ball, brick):
                # Destroy the brick
                brick.destroy()
                
                # Update score
                self.score.update(10)
                
                # Bounce the ball
                self.ball.bounce(vertical=True)
                
                # Break out of loop to avoid multiple collisions in one frame
                break