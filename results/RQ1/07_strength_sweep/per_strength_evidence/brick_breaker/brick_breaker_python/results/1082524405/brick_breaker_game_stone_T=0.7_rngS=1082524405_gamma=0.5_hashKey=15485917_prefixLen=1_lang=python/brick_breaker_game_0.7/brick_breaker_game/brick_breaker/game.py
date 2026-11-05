"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, entity updates,
and game state management.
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
    
    This class manages the game loop, updates all game entities,
    handles collisions, and determines game state changes.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (float): Width of the game screen, defaults to 800.0
            screen_height (float): Height of the game screen, defaults to 600.0
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Set up paddle bounds
        self.paddle.set_bounds(0, screen_width - self.paddle.width)
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Game state
        self.lives = 3
        self.running = False
        
    def _initialize_bricks(self) -> None:
        """
        Create and position the bricks at the top of the screen.
        """
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        """
        # Ball and wall collisions
        ball_rect = self.ball.get_rect()
        
        # Left and right walls
        if ball_rect[0] <= 0 or ball_rect[0] + ball_rect[2] >= self.screen_width:
            self.ball.bounce(horizontal=True)
            
        # Top wall
        if ball_rect[1] <= 0:
            self.ball.bounce(vertical=True)
            
        # Ball and paddle collision
        paddle_rect = self.paddle.get_rect()
        if check_collision(ball_rect, paddle_rect):
            self.ball.bounce(vertical=True)
            
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    brick.destroy()
                    self.ball.bounce(vertical=True)
                    self.score.update(10)
                    
        # Check if ball is out of bounds (player loses a life)
        if ball_rect[1] > self.screen_height:
            self.lives -= 1
            # Reset ball position
            self.ball.reset_position(self.screen_width / 2, self.screen_height / 2)
            self.ball.dx = 3.0
            self.ball.dy = -3.0
            
    def _update_entities(self) -> None:
        """
        Update all game entities' positions and states.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game this would be controlled by input)
        # For this implementation, we'll just move it slightly for demo purposes
        self.paddle.move(1)
        self.paddle.constrain_to_bounds()
        
        # Handle collisions
        self._handle_collisions()
        
    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: A message indicating the game has ended
        """
        self.running = True
        
        while self.running:
            # Update game entities
            self._update_entities()
            
            # Check win condition
            if self.score.is_win(len(self.bricks)):
                self.running = False
                return "You Win!"
                
            # Check loss condition
            if self.score.is_loss(self.lives):
                self.running = False
                return "Game Over! You Lost."
                
        return "Game ended"