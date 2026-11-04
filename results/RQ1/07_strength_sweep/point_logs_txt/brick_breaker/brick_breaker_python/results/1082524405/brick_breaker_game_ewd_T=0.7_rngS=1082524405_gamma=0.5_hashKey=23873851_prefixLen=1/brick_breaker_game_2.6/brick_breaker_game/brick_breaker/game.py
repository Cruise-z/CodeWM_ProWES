"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle, managing entities and game rules."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default screen size.

        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                brick = Brick(x, y)
                self.bricks.append(brick)

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Get pressed keys for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
                
            # Move the ball
            self.ball.move()
            
            # Check collisions
            self._handle_collisions()
            
            # Check game end conditions
            if self.score.is_game_over(self.ball.rect.y, self.screen_height):
                self.running = False
                
            if self.score.is_game_won(self.bricks):
                self.running = False
                
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                screen, 
                (255, 255, 255), 
                (self.ball.rect.centerx, self.ball.rect.centery), 
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                screen, 
                (0, 255, 0), 
                self.paddle.rect
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(
                        screen, 
                        brick.color, 
                        brick.rect
                    )
            
            # Update display
            pygame.display.flip()
            clock.tick(60)
            
        pygame.quit()

    def _handle_collisions(self) -> None:
        """Handle all collision logic between game entities."""
        # Ball and paddle collision
        if check_collision(self.ball.rect, self.paddle.rect):
            bounce_direction = handle_ball_paddle_collision(self.ball.rect, self.paddle.rect)
            self.ball.bounce(bounce_direction)
            
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                bounce_direction = handle_ball_brick_collision(self.ball.rect, brick.rect)
                self.ball.bounce(bounce_direction)
                brick.destroy()
                self.score.update(10)
                
        # Ball and wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')