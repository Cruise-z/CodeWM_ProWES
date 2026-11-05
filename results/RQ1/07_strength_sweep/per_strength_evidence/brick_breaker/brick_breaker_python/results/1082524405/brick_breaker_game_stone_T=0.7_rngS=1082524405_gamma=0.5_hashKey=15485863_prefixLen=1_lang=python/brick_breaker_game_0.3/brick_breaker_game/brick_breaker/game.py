"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score while handling game events and state transitions.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, updates game objects, handles
    collisions, and determines win/lose conditions.
    """

    def __init__(self, width: int = 800, height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            width (int): Screen width in pixels, defaults to 800
            height (int): Screen height in pixels, defaults to 600
        """
        self.width = width
        self.height = height
        
        # Initialize game objects
        self.ball = Ball(x=width // 2, y=height // 2)
        self.paddle = Paddle(
            x=width // 2 - 40,
            y=height - 30
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x=x, y=y))
        
        # Initialize score tracking
        self.score = Score()
        
        # Game state
        self.running = False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and continuously updates
        game objects until the game ends.
        """
        self.running = True
        
        # Main game loop
        while self.running:
            self._update()
            
            # Check win condition
            if self.score.is_win(len(self.bricks)):
                self.running = False
                
    def _update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles movement, collision detection, and score updates.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game, this would be controlled by input)
        # For now, we'll simulate simple paddle movement
        self.paddle.move(1)  # Move right
        
        # Handle wall collisions
        self._handle_wall_collisions()
        
        # Handle paddle collision
        self._handle_paddle_collision()
        
        # Handle brick collisions
        self._handle_brick_collisions()
        
        # Update score
        self.score.update(self.bricks)
        
    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with game boundaries (walls).
        """
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.width:
            self.ball.bounce(horizontal=True)
            
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Bottom wall (lose condition)
        if self.ball.y + self.ball.radius >= self.height:
            self.running = False  # Game over
            
    def _handle_paddle_collision(self) -> None:
        """
        Handle collision between ball and paddle.
        """
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        if check_collision(ball_rect, paddle_rect):
            horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(ball_rect, paddle_rect)
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
            
    def _handle_brick_collisions(self) -> None:
        """
        Handle collisions between ball and bricks.
        """
        ball_rect = self.ball.get_rect()
        
        for brick in self.bricks:
            if brick.destroyed:
                continue
                
            brick_rect = brick.get_rect()
            
            if check_collision(ball_rect, brick_rect):
                horizontal_bounce, vertical_bounce = handle_ball_brick_collision(ball_rect, brick_rect)
                self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                brick.destroy()
                break  # Only process one collision per frame for simplicity