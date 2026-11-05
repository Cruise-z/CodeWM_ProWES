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
    collisions, and tracks the game state including score and win/loss conditions.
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
        
        This method controls the game execution flow, updating positions,
        checking collisions, and managing game state until the game ends.
        """
        self.running = True
        
        while self.running:
            # Update game objects
            self._update()
            
            # Check win condition
            if self.score.is_win(len(self.bricks)):
                self.running = False
                break
                
            # Check loss condition (simplified - would normally check if ball falls below paddle)
            if self.ball.y > self.screen_height:
                self.running = False
                break
                
    def _update(self) -> None:
        """
        Update all game elements for one frame.
        
        This private method handles the core game logic including:
        - Moving the ball
        - Moving the paddle
        - Checking collisions
        - Updating the score
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game, this would be controlled by input)
        # For this implementation, we'll just move it left and right
        self.paddle.move('left', self.screen_width)
        if self.paddle.x <= 0:
            self.paddle.move('right', self.screen_width)
        elif self.paddle.x + self.paddle.width >= self.screen_width:
            self.paddle.move('left', self.screen_width)
            
        # Check wall collisions
        self._check_wall_collisions()
        
        # Check paddle collision
        self._check_paddle_collision()
        
        # Check brick collisions
        self._check_brick_collisions()
        
        # Update score
        self.score.update(self.bricks)
        
    def _check_wall_collisions(self) -> None:
        """
        Handle collisions with screen walls.
        
        This method checks if the ball hits the left, right, or top walls
        and reverses the appropriate velocity component.
        """
        ball_rect = self.ball.get_rect()
        
        # Left wall
        if ball_rect[0] <= 0:
            self.ball.bounce('horizontal')
            self.ball.x = 0  # Prevent sticking to wall
            
        # Right wall
        if ball_rect[0] + ball_rect[2] >= self.screen_width:
            self.ball.bounce('horizontal')
            self.ball.x = self.screen_width - ball_rect[2]  # Prevent sticking to wall
            
        # Top wall
        if ball_rect[1] <= 0:
            self.ball.bounce('vertical')
            self.ball.y = 0  # Prevent sticking to wall
            
    def _check_paddle_collision(self) -> None:
        """
        Handle collision between ball and paddle.
        
        This method detects if the ball collides with the paddle and
        responds appropriately by bouncing the ball.
        """
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        if check_collision(ball_rect, paddle_rect):
            # Determine collision direction and bounce
            collision_dir = get_collision_direction(ball_rect, paddle_rect)
            self.ball.bounce(collision_dir)
            
            # Ensure ball doesn't stick to paddle
            if collision_dir == 'vertical':
                # Move ball above paddle
                self.ball.y = self.paddle.y - self.ball.radius * 2
                
    def _check_brick_collisions(self) -> None:
        """
        Handle collisions between ball and bricks.
        
        This method checks for collisions with all bricks and destroys
        collided bricks, then bounces the ball accordingly.
        """
        ball_rect = self.ball.get_rect()
        
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                
                if check_collision(ball_rect, brick_rect):
                    # Determine collision direction and bounce
                    collision_dir = get_collision_direction(ball_rect, brick_rect)
                    self.ball.bounce(collision_dir)
                    
                    # Destroy the brick
                    brick.destroy()
                    
                    # Ensure ball doesn't get stuck in brick
                    if collision_dir == 'horizontal':
                        # Move ball away from brick horizontally
                        if self.ball.x < brick.x:
                            self.ball.x = brick.x - self.ball.radius * 2
                        else:
                            self.ball.x = brick.x + brick.width + self.ball.radius * 2
                    elif collision_dir == 'vertical':
                        # Move ball away from brick vertically
                        if self.ball.y < brick.y:
                            self.ball.y = brick.y - self.ball.radius * 2
                        else:
                            self.ball.y = brick.y + brick.height + self.ball.radius * 2
                    break  # Only handle first collision per frame