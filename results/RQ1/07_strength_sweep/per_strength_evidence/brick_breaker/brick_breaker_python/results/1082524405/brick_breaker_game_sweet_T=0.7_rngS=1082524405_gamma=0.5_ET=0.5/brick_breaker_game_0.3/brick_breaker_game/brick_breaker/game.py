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
    
    This class manages the game state, updates game entities, and handles
    the core game loop and rules.
    """
    
    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default screen dimensions and entities.
        
        Args:
            screen_width (float): Width of the game screen, defaults to 800.0
            screen_height (float): Height of the game screen, defaults to 600.0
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
        self.score = Score()
        
        # Game state flags
        self.running = False
        self.game_over = False
        self.win = False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, updating entities and
        checking game conditions until the game ends.
        """
        self.running = True
        self.game_over = False
        self.win = False
        
        while self.running and not self.game_over:
            # In a real implementation, this would handle events and input
            # For this simplified version, we'll just update the game state
            
            # Update ball position
            self.ball.move()
            
            # Check wall collisions
            self._handle_wall_collisions()
            
            # Check paddle collision
            self._handle_paddle_collision()
            
            # Check brick collisions
            self._handle_brick_collisions()
            
            # Update score
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.is_win(len(self.bricks)):
                self.win = True
                self.running = False
                
            # In a real implementation, this would check for loss conditions
            # For example, if ball falls below paddle
            
        # Game has ended
        self.game_over = True
        
    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with screen boundaries.
        
        Adjusts ball velocity when it hits the edges of the screen.
        """
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
            
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Bottom wall (loss condition in a more complete implementation)
        # For now, we'll just let the ball pass through the bottom
        # In a full implementation, this would set game_over = True
        
    def _handle_paddle_collision(self) -> None:
        """
        Handle collision between ball and paddle.
        
        Updates ball direction when it hits the paddle.
        """
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        if check_collision(ball_rect, paddle_rect):
            # Determine collision direction and bounce accordingly
            collision_dir = get_collision_direction(ball_rect, paddle_rect)
            self.ball.bounce(collision_dir)
            
    def _handle_brick_collisions(self) -> None:
        """
        Handle collisions between ball and bricks.
        
        Destroys bricks when hit by the ball and updates ball direction.
        """
        ball_rect = self.ball.get_rect()
        
        # Check collision with each brick
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                
                if check_collision(ball_rect, brick_rect):
                    # Destroy the brick
                    brick.destroy()
                    
                    # Determine collision direction and bounce accordingly
                    collision_dir = get_collision_direction(ball_rect, brick_rect)
                    self.ball.bounce(collision_dir)
                    break  # Only process one collision per frame for simplicity
                    
    def get_game_state(self) -> Tuple[bool, bool, int]:
        """
        Get the current game state.
        
        Returns:
            Tuple[bool, bool, int]: A tuple containing (is_running, is_game_over, score)
        """
        return (self.running, self.game_over, self.score.score)