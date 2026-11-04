"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, updates game objects, and handles
    the main game loop.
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
        
        # Initialize game objects
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2
        )
        
        self.paddle = Paddle(
            x=screen_width / 2 - 50,
            y=screen_height - 50
        )
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 80.0
        brick_height = 30.0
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
        
        This method initializes the game state and enters the main loop
        where game updates and rendering would occur.
        """
        self.running = True
        while self.running:
            self._update()
            # In a full implementation, this would include rendering logic
            # For now, we'll just simulate the game loop

    def _update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles all game logic updates including:
        - Ball movement
        - Collision detection
        - Brick destruction
        - Score updates
        """
        # Move the ball
        self.ball.move()
        
        # Handle collisions with walls
        self._handle_wall_collisions()
        
        # Handle collision with paddle
        self._handle_paddle_collision()
        
        # Handle collisions with bricks
        self._handle_brick_collisions()

    def _handle_wall_collisions(self) -> None:
        """
        Handle ball collisions with screen walls.
        
        Changes ball direction when it hits the left, right, or top walls.
        """
        # Left wall
        if self.ball.x - self.ball.radius <= 0:
            self.ball.bounce('horizontal')
            self.ball.x = self.ball.radius  # Prevent sticking
            
        # Right wall
        if self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
            self.ball.x = self.screen_width - self.ball.radius  # Prevent sticking
            
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            self.ball.y = self.ball.radius  # Prevent sticking

    def _handle_paddle_collision(self) -> None:
        """
        Handle collision between ball and paddle.
        
        Changes ball direction when it hits the paddle.
        """
        paddle_rect = self.paddle.get_rect()
        ball_rect = (
            self.ball.x - self.ball.radius,
            self.ball.y - self.ball.radius,
            self.ball.radius * 2,
            self.ball.radius * 2
        )
        
        if check_collision(paddle_rect, ball_rect):
            # Only bounce if ball is moving downward
            if self.ball.speed_y > 0:
                self.ball.bounce('vertical')
                # Add some angle based on where the ball hits the paddle
                relative_x = (self.paddle.x + self.paddle.width / 2) - self.ball.x
                self.ball.speed_x = -relative_x / 10

    def _handle_brick_collisions(self) -> None:
        """
        Handle collisions between ball and bricks.
        
        Destroys bricks that are hit by the ball and updates the score.
        """
        # Create a copy of the bricks list to avoid modification during iteration
        bricks_to_check = [brick for brick in self.bricks if not brick.destroyed]
        
        for brick in bricks_to_check:
            brick_rect = brick.get_rect()
            ball_rect = (
                self.ball.x - self.ball.radius,
                self.ball.y - self.ball.radius,
                self.ball.radius * 2,
                self.ball.radius * 2
            )
            
            if check_collision(brick_rect, ball_rect):
                # Destroy the brick
                if brick.destroy():
                    # Update score
                    self.score.update(brick.points)
                    
                    # Reverse ball direction
                    self.ball.bounce('vertical')
                    
                    # Check win condition
                    if self.score.is_win():
                        self.running = False
                    break  # Only process one collision per frame