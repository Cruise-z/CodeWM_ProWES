"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, updates, and rendering.
    
    Attributes:
        screen: Pygame display surface.
        clock: Pygame clock for controlling frame rate.
        ball: The game ball entity.
        paddle: The player paddle entity.
        bricks: List of brick entities.
        score: Score tracking object.
        running: Flag indicating if the game loop should continue.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800).
            screen_height: Height of the game screen (default: 600).
        """
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
        # Initialize game entities
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score(len(self.bricks))
        
        # Game state
        self.running = True

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y)
                self.bricks.append(brick)

    def run(self) -> None:
        """Main game loop."""
        while self.running:
            self._handle_events()
            self._update()
            self._render()
            self.clock.tick(60)  # 60 FPS

    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """Update game state."""
        # Move the paddle
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
            
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen.get_width())
        
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        handle_wall_collisions(self.ball, 
                              self.screen.get_width(), 
                              self.screen.get_height())
        
        # Check paddle collision
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check brick collisions
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                self.score.update(bricks_destroyed=1, points=10)
        
        # Check if game is over
        if self.ball.rect.bottom >= self.screen.get_height():
            self.score.lose()

    def _render(self) -> None:
        """Render all game elements."""
        self.screen.fill((0, 0, 0))  # Clear screen with black
        
        # Draw ball
        pygame.draw.circle(self.screen, 
                          (255, 255, 255), 
                          (self.ball.rect.centerx, self.ball.rect.centery), 
                          self.ball.rect.width // 2)
        
        # Draw paddle
        pygame.draw.rect(self.screen, 
                        (0, 255, 0), 
                        self.paddle.rect)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(self.screen, 
                               brick.color, 
                               brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over or win message
        if self.score.game_over:
            if self.score.won:
                message = "You Win!"
            else:
                message = "Game Over"
                
            font = pygame.font.Font(None, 72)
            text = font.render(message, True, (255, 255, 255))
            text_rect = text.get_rect(center=(self.screen.get_width()//2, 
                                            self.screen.get_height()//2))
            self.screen.blit(text, text_rect)
        
        pygame.display.flip()