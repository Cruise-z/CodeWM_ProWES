"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between game components.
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
    
    This class manages the game state, entities, and the main game loop.
    It handles initialization, updating game objects, checking collisions,
    and determining game outcomes.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width (int): Width of the game screen, defaults to 800
            screen_height (int): Height of the game screen, defaults to 600
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Set up initial ball velocity
        self.ball.set_velocity(4.0, -4.0)
        
        # Initialize bricks
        self._setup_bricks()
        
        # Set total bricks for win condition
        self.score.set_total_bricks(len(self.bricks))
        
    def _setup_bricks(self) -> None:
        """Set up the initial arrangement of bricks."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball and wall collisions
        if self.ball.get_position()[0] <= self.ball.radius or \
           self.ball.get_position()[0] >= self.screen_width - self.ball.radius:
            self.ball.bounce(horizontal=True)
            
        if self.ball.get_position()[1] <= self.ball.radius:
            self.ball.bounce(vertical=True)
            
        # Ball and paddle collision
        ball_pos = self.ball.get_position()
        paddle_bounds = self.paddle.get_bounds()
        
        # Create a dictionary representation for collision check
        ball_obj = {
            'x': ball_pos[0] - self.ball.radius,
            'y': ball_pos[1] - self.ball.radius,
            'width': self.ball.radius * 2,
            'height': self.ball.radius * 2
        }
        
        paddle_obj = {
            'x': paddle_bounds[0],
            'y': paddle_bounds[1],
            'width': paddle_bounds[2],
            'height': paddle_bounds[3]
        }
        
        if check_collision(ball_obj, paddle_obj):
            self.ball.bounce(vertical=True)
            
        # Ball and brick collisions
        for brick in self.bricks:
            if brick.is_destroyed():
                continue
                
            brick_bounds = brick.get_bounds()
            
            # Create dictionary representations for collision check
            brick_obj = {
                'x': brick_bounds[0],
                'y': brick_bounds[1],
                'width': brick_bounds[2],
                'height': brick_bounds[3]
            }
            
            if check_collision(ball_obj, brick_obj):
                # Determine collision direction for proper bounce
                brick_pos = brick.get_position()
                brick_size = (brick_bounds[2], brick_bounds[3])
                horiz_coll, vert_coll = get_collision_direction(
                    ball_pos, brick_pos, brick_size
                )
                
                # Bounce based on collision direction
                if horiz_coll or vert_coll:
                    self.ball.bounce(horizontal=horiz_coll, vertical=vert_coll)
                
                # Destroy the brick and update score
                brick.destroy()
                self.score.update(points=10, bricks_destroyed=1)
                break  # Only process one collision per frame
                
    def _update_game_state(self) -> None:
        """Update the state of all game entities."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Check if ball fell below paddle
        if self.ball.get_position()[1] > self.screen_height:
            self.score.lose_life()
            # Reset ball position
            self.ball.set_position(self.screen_width // 2, self.screen_height // 2)
            self.ball.set_velocity(4.0, -4.0)
            
    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: A message indicating the game outcome.
        """
        # Main game loop
        running = True
        while running:
            # Update game state
            self._update_game_state()
            
            # Check win condition
            if self.score.is_win():
                return "Congratulations! You won!"
                
            # Check lose condition
            if self.score.is_game_over():
                return "Game Over! Better luck next time."
                
        return "Game completed"