"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    detect_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks - 8 rows, 10 columns
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        
        for row in range(8):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score manager
        self.score = Score()
        self.score.set_max_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        
    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: A success message when the game finishes
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        clock = pygame.time.Clock()
        pygame.display.set_caption("Brick Breaker")
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self._update()
            
            # Render everything
            screen.fill((0, 0, 0))
            self._render(screen)
            
            # Update display
            pygame.display.flip()
            clock.tick(60)
            
            # Check win/lose conditions
            if self.score.is_game_over():
                self.running = False
                return "Game Over! Final Score: " + str(self.score.get_score())
            elif self.score.is_level_complete():
                self.running = False
                return "Level Complete! Final Score: " + str(self.score.get_score())
        
        pygame.quit()
        return "Game finished successfully"
    
    def _update(self) -> None:
        """Update game state including ball movement and collision handling."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
        
        # Handle paddle collision
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle brick collisions
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                self.score.update(10, 1)
    
    def _render(self, screen: pygame.Surface) -> None:
        """Render all game entities to the screen.
        
        Args:
            screen: Pygame surface to render to
        """
        # Draw ball
        pygame.draw.circle(
            screen,
            self.ball.color,
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw paddle
        paddle_rect = self.paddle.get_rect()
        pygame.draw.rect(screen, self.paddle.color, paddle_rect)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                pygame.draw.rect(screen, brick.color, brick_rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.get_lives()}", True, (255, 255, 255))
        screen.blit(lives_text, (10, 50))