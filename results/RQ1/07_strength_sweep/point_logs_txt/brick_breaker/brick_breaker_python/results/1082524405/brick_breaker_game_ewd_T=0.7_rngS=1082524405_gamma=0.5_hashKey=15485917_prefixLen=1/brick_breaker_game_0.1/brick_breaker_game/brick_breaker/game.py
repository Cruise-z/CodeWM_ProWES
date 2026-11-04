"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, entity updates,
collision detection, and score management.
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
    
    This class manages the game state, updates all entities,
    handles collisions, and tracks the score.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default entities and settings.
        
        Args:
            screen_width (float): Width of the game screen
            screen_height (float): Height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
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
        self.score = Score(self.bricks)
        
        # Game state
        self.running = False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and continuously updates
        entities, checks for collisions, and renders the game until
        the game ends.
        """
        self.running = True
        
        while self.running:
            # Update game entities
            self._update_entities()
            
            # Check for collisions
            self._check_collisions()
            
            # Update score
            self.score.update()
            
            # Check win/lose conditions
            if self.score.is_win():
                self.running = False
                break
                
            # In a real implementation, we would also check for loss conditions
            # and handle rendering here
            
    def _update_entities(self) -> None:
        """
        Update all game entities.
        
        This method moves the ball and handles any necessary entity updates.
        """
        self.ball.move()
        
        # Simple boundary checking for the ball
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Check if ball falls below paddle (loss condition)
        if self.ball.y > self.screen_height:
            self.running = False
            
    def _check_collisions(self) -> None:
        """
        Check for collisions between entities and handle responses.
        
        This method detects collisions between the ball and other game objects
        and applies appropriate responses such as bouncing or brick destruction.
        """
        ball_rect = self.ball.get_rect()
        
        # Check collision with paddle
        paddle_rect = self.paddle.get_rect()
        if check_collision(ball_rect, paddle_rect):
            collision_dir = get_collision_direction(ball_rect, paddle_rect)
            self.ball.bounce(collision_dir)
            
        # Check collision with bricks
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    collision_dir = get_collision_direction(ball_rect, brick_rect)
                    self.ball.bounce(collision_dir)
                    brick.destroy()
                    break  # Only process one collision per frame for simplicity