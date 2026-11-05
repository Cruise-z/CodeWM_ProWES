"""Game lifecycle orchestration for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle, including initialization, updates, and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Score tracking
        self.score = Score()
        
        # Game state
        self.running = False
        
    def _create_bricks(self) -> None:
        """Create a grid of bricks."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the bricks
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                brick = Brick(x, y)
                self.bricks.append(brick)
    
    def run(self) -> None:
        """Run the main game loop."""
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Get pressed keys for continuous movement
            keys = pygame.key.get_pressed()
            
            # Move paddle
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
                
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control frame rate
            self.clock.tick(60)
            
        # Clean up
        pygame.quit()
        
    def _update(self) -> None:
        """Update game state."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        # Ball with walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
            
        # Ball with paddle
        collision_type = handle_ball_paddle_collision(self.ball.rect, self.paddle.rect)
        if collision_type != 'none':
            self.ball.bounce(collision_type)
            
        # Ball with bricks
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.destroyed:
                collision_type = handle_ball_brick_collision(self.ball.rect, brick.rect)
                if collision_type != 'none':
                    brick.destroy()
                    bricks_to_remove.append(brick)
                    self.score.update(10)
                    self.ball.bounce(collision_type)
                    
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
            
        # Check win condition
        if len([b for b in self.bricks if not b.destroyed]) == 0:
            print("You Win!")
            self.running = False
            
        # Check loss condition (ball falls below paddle)
        if self.ball.rect.top > self.screen_height:
            print("Game Over!")
            self.running = False
            
    def _render(self) -> None:
        """Render all game objects."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (self.ball.rect.centerx, self.ball.rect.centery),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (0, 255, 0),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
                
        # Draw score
        font = pygame.font.SysFont(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()