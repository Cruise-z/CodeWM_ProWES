"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score while handling game state transitions.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, get_collision_direction
from .score import Score


class Game:
    """
    Main game controller that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game objects, handles
    collisions, and determines game state (win/lose).
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width (float): Width of the game screen, defaults to 800.0
            screen_height (float): Height of the game screen, defaults to 600.0
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game objects
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2 - 40, screen_height - 30)
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (screen_width - (brick_cols * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score tracking
        self.score = Score()
        
        # Game state
        self.running = False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, updating game objects and
        checking for win/lose conditions until the game ends.
        """
        self.running = True
        
        while self.running:
            # Update game objects
            self._update()
            
            # Check win condition
            if self.score.is_game_won(self.bricks):
                self.running = False
                break
                
            # Check lose condition
            if self.score.is_game_lost(self.ball.y, self.screen_height):
                self.running = False
                break
                
    def _update(self) -> None:
        """
        Update all game objects and handle collisions.
        
        This private method handles the core game logic including
        ball movement, collision detection, and score updates.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real implementation, this would be controlled by input)
        # For this test version, we'll just keep it stationary
        # In a full implementation, this would be controlled by player input
        
        # Handle wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Handle paddle collision
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        if check_collision(ball_rect, paddle_rect):
            collision_dir = get_collision_direction(ball_rect, paddle_rect)
            self.ball.bounce(collision_dir)
            
        # Handle brick collisions
        for brick in self.bricks:
            if brick.destroyed:
                continue
                
            brick_rect = brick.get_rect()
            if check_collision(ball_rect, brick_rect):
                collision_dir = get_collision_direction(ball_rect, brick_rect)
                self.ball.bounce(collision_dir)
                brick.destroy()
                break  # Only process one collision per frame for simplicity
                
        # Update score
        self.score.update(self.bricks)