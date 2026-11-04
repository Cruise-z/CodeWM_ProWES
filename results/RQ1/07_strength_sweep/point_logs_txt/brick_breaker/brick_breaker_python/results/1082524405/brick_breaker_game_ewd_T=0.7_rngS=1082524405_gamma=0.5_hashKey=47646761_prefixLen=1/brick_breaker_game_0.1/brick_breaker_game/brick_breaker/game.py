"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, entity updates,
collision detection, and game state management.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, get_collision_direction
from .score import Score


class Game:
    """
    Orchestrates the main game loop and manages game entities.
    
    This class handles the game's lifecycle, including initialization,
    updating game state, rendering, and determining win/loss conditions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (int): Width of the game screen, defaults to 800
            screen_height (int): Height of the game screen, defaults to 600
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = 50 + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Game state
        self.score = Score()
        self.running = True
        self.clock = pygame.time.Clock()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, updating game state,
        checking collisions, and rendering the game screen.
        """
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle continuous key presses
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
                
            # Update game state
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
            if self.score.is_win(self.bricks):
                print("You Win!")
                self.running = False
                
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)
            
        # Quit Pygame
        pygame.quit()
        
    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with screen walls.
        
        Changes ball direction when it hits the left, right, or top walls.
        """
        ball_rect = self.ball.get_rect()
        
        # Left and right walls
        if ball_rect[0] <= 0 or ball_rect[0] + ball_rect[2] >= self.screen_width:
            self.ball.bounce('horizontal')
            
        # Top wall
        if ball_rect[1] <= 0:
            self.ball.bounce('vertical')
            
    def _handle_paddle_collision(self) -> None:
        """
        Handle collision between ball and paddle.
        
        Detects if the ball hits the paddle and bounces it accordingly.
        """
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        if check_collision(ball_rect, paddle_rect):
            collision_direction = get_collision_direction(ball_rect, paddle_rect)
            self.ball.bounce(collision_direction)
            
    def _handle_brick_collisions(self) -> None:
        """
        Handle collisions between ball and bricks.
        
        Destroys bricks that are hit by the ball and changes ball direction.
        """
        ball_rect = self.ball.get_rect()
        
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    # Determine collision direction and bounce
                    collision_direction = get_collision_direction(ball_rect, brick_rect)
                    self.ball.bounce(collision_direction)
                    
                    # Destroy the brick
                    brick.destroy()
                    break  # Only handle one collision per frame
                    
    def _render(self) -> None:
        """
        Render all game elements to the screen.
        
        Clears the screen and draws the ball, paddle, and bricks.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        ball_rect = self.ball.get_rect()
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(ball_rect[0] + ball_rect[2]/2), int(ball_rect[1] + ball_rect[3]/2)),
            int(ball_rect[2]/2)
        )
        
        # Draw paddle
        paddle_rect = self.paddle.get_rect()
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            paddle_rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    brick_rect
                )
        
        # Update display
        pygame.display.flip()