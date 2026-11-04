"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state and flow.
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
    
    This class manages the game entities (ball, paddle, bricks), handles
    game logic (movement, collisions, scoring), and controls the main game loop.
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
                
        # Initialize score system
        self.score = Score()
        self.score.set_max_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and runs the game loop until
        the game ends (either win or loss condition is met).
        """
        self.running = True
        
        while self.running:
            # Handle game logic
            self._update()
            
            # Check win/loss conditions
            if self.score.is_win():
                self.running = False
                break
            elif self.score.is_loss():
                self.running = False
                break
                
    def _update(self) -> None:
        """
        Update game state for one frame.
        
        This private method handles the core game logic including:
        - Moving the ball
        - Moving the paddle
        - Checking collisions
        - Updating score
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real implementation this would be handled by input)
        # For now we'll just keep it stationary
        # In a full implementation, this would respond to user input
        
        # Check wall collisions
        self._handle_wall_collisions()
        
        # Check paddle collision
        self._handle_paddle_collision()
        
        # Check brick collisions
        self._handle_brick_collisions()
        
        # Update score
        self.score.update(self.bricks)
        
    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with screen walls.
        
        This method checks if the ball hits the left, right, or top walls
        and reverses the appropriate velocity component.
        """
        ball_rect = self.ball.get_rect()
        
        # Left wall
        if ball_rect[0] <= 0:
            self.ball.bounce('horizontal')
            self.ball.x = 0  # Prevent ball from going outside screen
            
        # Right wall
        if ball_rect[0] + ball_rect[2] >= self.screen_width:
            self.ball.bounce('horizontal')
            self.ball.x = self.screen_width - ball_rect[2]  # Prevent ball from going outside screen
            
        # Top wall
        if ball_rect[1] <= 0:
            self.ball.bounce('vertical')
            self.ball.y = 0  # Prevent ball from going outside screen
            
        # Bottom wall (lose condition)
        if ball_rect[1] + ball_rect[3] >= self.screen_height:
            # In a full implementation, this would trigger a loss
            pass
            
    def _handle_paddle_collision(self) -> None:
        """
        Handle collision between the ball and the paddle.
        
        This method checks if the ball collides with the paddle and
        responds appropriately by bouncing the ball.
        """
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        if check_collision(ball_rect, paddle_rect):
            # Determine collision direction and bounce
            collision_dir = get_collision_direction(ball_rect, paddle_rect)
            self.ball.bounce(collision_dir)
            
            # Adjust ball position to prevent sticking
            if collision_dir == 'vertical':
                # Position ball above paddle to avoid immediate re-collision
                self.ball.y = self.paddle.y - self.ball.radius * 2
                
    def _handle_brick_collisions(self) -> None:
        """
        Handle collisions between the ball and bricks.
        
        This method checks for collisions with each brick and destroys
        collided bricks while bouncing the ball.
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
                    
                    # Adjust ball position to prevent sticking
                    if collision_dir == 'horizontal':
                        # Position ball outside brick horizontally
                        if self.ball.x < brick.x:
                            self.ball.x = brick.x - self.ball.radius * 2
                        else:
                            self.ball.x = brick.x + brick.width + self.ball.radius * 2
                    elif collision_dir == 'vertical':
                        # Position ball outside brick vertically
                        if self.ball.y < brick.y:
                            self.ball.y = brick.y - self.ball.radius * 2
                        else:
                            self.ball.y = brick.y + brick.height + self.ball.radius * 2
                    break  # Only process first collision per frame