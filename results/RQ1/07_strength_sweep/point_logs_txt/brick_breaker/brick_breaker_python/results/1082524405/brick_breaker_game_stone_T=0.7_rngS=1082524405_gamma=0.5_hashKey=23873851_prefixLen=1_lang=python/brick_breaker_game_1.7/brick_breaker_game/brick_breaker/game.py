"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_brick_collision, handle_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities."""

    def __init__(self, width: int = 800, height: int = 600) -> None:
        """Initialize the game with default window dimensions.

        Args:
            width: Window width in pixels (default: 800)
            height: Window height in pixels (default: 600)
        """
        self.width = width
        self.height = height
        self.screen = None
        self.clock = None
        self.running = False
        
        # Initialize game entities
        self.ball = Ball(400, 300, 5, 5)
        self.paddle = Paddle(350, 550, 100, 20)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height, colors[row])
                self.bricks.append(brick)
        
        self.score = Score()
        self.lives = 3

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        self.screen = pygame.display.set_mode((self.width, self.height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update()
            self._draw()
            self.clock.tick(60)
        
        pygame.quit()

    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_ESCAPE:
                    self.running = False

    def _update(self) -> None:
        """Update game state."""
        # Move the paddle
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left')
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right')
            
        # Keep paddle within screen bounds
        if self.paddle.x < 0:
            self.paddle.x = 0
        if self.paddle.x + self.paddle.width > self.width:
            self.paddle.x = self.width - self.paddle.width
            
        # Move the ball
        self.ball.move()
        
        # Ball collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Ball collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_collision(self.ball, self.paddle)
            
        # Ball collision with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_brick_collision(self.ball, brick):
                handle_collision(self.ball, None, brick)
                self.score.update(10)
                break
                
        # Ball falls below paddle
        if self.ball.y - self.ball.radius > self.height:
            self.lives -= 1
            if self.lives <= 0:
                self.running = False
            else:
                # Reset ball position
                self.ball.x = 400
                self.ball.y = 300
                self.ball.dx = 5
                self.ball.dy = 5
                
    def _draw(self) -> None:
        """Draw all game elements."""
        self.screen.fill((0, 0, 0))  # Clear screen with black
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), 
                        (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height))
        
        # Draw ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (int(self.ball.x), int(self.ball.y)), self.ball.radius)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(self.screen, brick.color, 
                               (brick.x, brick.y, brick.width, brick.height))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        pygame.display.flip()