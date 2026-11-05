"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import handle_collision
from .score import Score


class Game:
    """Orchestrates the main game loop and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = None
        self.clock = None
        
        # Initialize game entities
        self.ball = Ball(400, 300, 5, 5)
        self.paddle = Paddle(350, 550, 100, 20)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), 
                         (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        self.score = Score()
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        """
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
        self.running = True
        while self.running:
            self._handle_events()
            self._update()
            self._draw()
            self.clock.tick(60)  # 60 FPS
        
        pygame.quit()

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
            self.paddle.move('left')
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right')
            
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        collision_occurred, score_change = handle_collision(
            self.ball, self.paddle, self.bricks)
        
        # Update score if collision occurred
        if collision_occurred:
            self.score.update(score_change)
            
        # Check win condition
        if self.score.check_win(self.bricks):
            print("Congratulations! You won!")
            self.running = False
            
        # Check loss condition
        if self.score.check_loss(self.ball.y, self.screen_height):
            print("Game Over! Ball fell below screen.")
            self.running = False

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
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        pygame.display.flip()