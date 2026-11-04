"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, entity updates,
and game state management.
"""

from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision, get_collision_direction
from brick_breaker.score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, updates all entities, handles
    collisions, and determines win/lose conditions.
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
        
        # Create initial bricks
        self._create_bricks()
        
        # Set up score tracking
        self.score.set_max_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        
    def _create_bricks(self) -> None:
        """Create the initial arrangement of bricks."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Brick parameters
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        start_x = (self.screen_width - (cols * (brick_width + brick_padding) - brick_padding)) / 2
        start_y = 50.0
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Get ball's bounding rectangle
        ball_rect = self.ball.get_rect()
        
        # Check collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
            
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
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
                    break  # Only handle one collision per frame
                    
    def _update_entities(self) -> None:
        """Update all game entities."""
        # Move the ball
        self.ball.move()
        
        # Update score based on destroyed bricks
        self.score.update(self.bricks)
        
    def _check_game_over(self) -> bool:
        """
        Check if the game has ended (win or lose).
        
        Returns:
            bool: True if the game is over, False otherwise
        """
        # Check for win condition
        if self.score.is_win():
            return True
            
        # Check for lose condition
        if self.score.is_loss(self.ball.y, self.screen_height):
            return True
            
        return False
        
    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: A message indicating the game result
        """
        self.running = True
        
        while self.running:
            # Handle collisions
            self._handle_collisions()
            
            # Update entities
            self._update_entities()
            
            # Check if game is over
            if self._check_game_over():
                self.running = False
                
        # Return appropriate message based on outcome
        if self.score.is_win():
            return "Congratulations! You won!"
        else:
            return "Game Over! Try again."