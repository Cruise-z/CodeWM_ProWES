"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializing and coordinating
all game entities and rules.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Manages the overall game state and lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize a new Game instance.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Setup screen
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Game state
        self.score = Score()
        self.running = False
        
    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_rows = 5
        brick_cols = 10
        
        # Calculate starting position to center the brick wall
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), 
                         (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and runs the main event loop
        until the game is exited.
        """
        self.running = True
        clock = pygame.time.Clock()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Keep paddle in bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move ball
            self.ball.move()
            
            # Handle collisions
            # Ball with paddle
            handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Ball with bricks
            for brick in self.bricks:
                if handle_ball_brick_collision(self.ball, brick):
                    self.score.update(10)
            
            # Check if ball is out of bounds (lose a life)
            if self.ball.rect.y > self.screen_height:
                # Reset ball position
                self.ball.rect.x = self.screen_width // 2
                self.ball.rect.y = self.screen_height // 2
                # Reset ball speed
                self.ball.speed_x = 5.0
                self.ball.speed_y = -5.0
                
            # Check win condition
            destroyed_bricks = sum(1 for brick in self.bricks if brick.is_destroyed)
            if self.score.is_game_won(len(self.bricks), destroyed_bricks):
                print("Congratulations! You won!")
                self.running = False
            
            # Draw everything
            self.screen.fill((0, 0, 0))
            
            # Draw ball
            pygame.draw.circle(self.screen, (255, 255, 255), 
                             (self.ball.rect.centerx, self.ball.rect.centery), 
                             self.ball.radius)
            
            # Draw paddle
            pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed:
                    pygame.draw.rect(self.screen, brick.color, brick.rect)
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)
        
        pygame.quit()