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
        Initialize the game with default entities and state.
        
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
        
        # Game state
        self.running = False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, updating entities and checking
        for game end conditions until the game is over.
        """
        self.running = True
        
        while self.running:
            # Update game state
            self._update()
            
            # Check for win/lose conditions
            if self.score.has_won(self.bricks):
                self.running = False
                break
                
            if self.score.has_lost():
                self.running = False
                break
    
    def _update(self) -> None:
        """
        Update all game entities and handle collisions.
        
        This private method handles the core game logic including:
        - Moving the ball
        - Moving the paddle
        - Checking collisions
        - Updating the score
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real implementation, this would be based on input)
        # For now we'll just move it left and right in a simple pattern
        if self.paddle.x <= 0:
            self.paddle.move('right', self.screen_width)
        elif self.paddle.x + self.paddle.width >= self.screen_width:
            self.paddle.move('left', self.screen_width)
        else:
            # Simple AI to follow the ball
            if self.ball.x < self.paddle.x + self.paddle.width / 2:
                self.paddle.move('left', self.screen_width)
            else:
                self.paddle.move('right', self.screen_width)
        
        # Check collisions with walls
        self._check_wall_collisions()
        
        # Check collisions with paddle
        self._check_paddle_collision()
        
        # Check collisions with bricks
        self._check_brick_collisions()
        
        # Update score based on destroyed bricks
        self.score.update(self.bricks)
        
        # Check if ball is out of bounds (lose a life)
        if self.ball.y > self.screen_height:
            self.score.lose_life()
            # Reset ball position
            self.ball.x = self.screen_width / 2
            self.ball.y = self.screen_height / 2
            self.ball.dx = 5.0
            self.ball.dy = -5.0
    
    def _check_wall_collisions(self) -> None:
        """
        Handle collisions with screen boundaries.
        
        This method checks if the ball hits the left, right, or top walls
        and reverses the appropriate velocity component.
        """
        # Left wall collision
        if self.ball.x - self.ball.radius <= 0:
            self.ball.bounce('horizontal')
            self.ball.x = self.ball.radius  # Prevent sticking
            
        # Right wall collision
        if self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
            self.ball.x = self.screen_width - self.ball.radius  # Prevent sticking
            
        # Top wall collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            self.ball.y = self.ball.radius  # Prevent sticking
    
    def _check_paddle_collision(self) -> None:
        """
        Handle collision between ball and paddle.
        
        When the ball collides with the paddle, it bounces with the
        appropriate direction based on where it hit the paddle.
        """
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        if check_collision(ball_rect, paddle_rect):
            # Determine collision direction
            collision_dir = get_collision_direction(ball_rect, paddle_rect)
            self.ball.bounce(collision_dir)
            
            # Adjust ball position to prevent sticking
            if collision_dir == 'vertical':
                if self.ball.dy > 0:  # Ball moving down
                    self.ball.y = self.paddle.y - self.ball.radius
                else:  # Ball moving up
                    self.ball.y = self.paddle.y + self.paddle.height + self.ball.radius
    
    def _check_brick_collisions(self) -> None:
        """
        Handle collisions between ball and bricks.
        
        When the ball hits a brick, the brick is destroyed and the ball
        bounces in the appropriate direction.
        """
        ball_rect = self.ball.get_rect()
        
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                
                if check_collision(ball_rect, brick_rect):
                    # Determine collision direction
                    collision_dir = get_collision_direction(ball_rect, brick_rect)
                    self.ball.bounce(collision_dir)
                    
                    # Destroy the brick
                    brick.destroy()
                    
                    # Adjust ball position to prevent sticking
                    if collision_dir == 'horizontal':
                        if self.ball.dx > 0:  # Ball moving right
                            self.ball.x = brick.x - self.ball.radius
                        else:  # Ball moving left
                            self.ball.x = brick.x + brick.width + self.ball.radius
                    elif collision_dir == 'vertical':
                        if self.ball.dy > 0:  # Ball moving down
                            self.ball.y = brick.y - self.ball.radius
                        else:  # Ball moving up
                            self.ball.y = brick.y + brick.height + self.ball.radius
                    break  # Only process one collision per frame