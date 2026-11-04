"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_brick_collision
from .score import Score


class Game:
    """Orchestrates the Brick Breaker game lifecycle and logic."""

    def __init__(self, width: int = 800, height: int = 600) -> None:
        """Initialize the game with default screen size.

        Args:
            width: Width of the game window.
            height: Height of the game window.
        """
        self.width: int = width
        self.height: int = height
        self.screen: Optional[pygame.Surface] = None
        self.clock: Optional[pygame.time.Clock] = None
        self.ball: Ball = Ball(400, 300, 5, 5)
        self.paddle: Paddle = Paddle(360, 550, 80, 10)
        self.bricks: List[Brick] = []
        self.score: Score = Score()
        self.lives: int = 3
        self.game_over: bool = False
        self.won: bool = False
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks for the game."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        self.screen = pygame.display.set_mode((self.width, self.height))
        self.clock = pygame.time.Clock()
        pygame.display.set_caption("Brick Breaker")
        
        running = True
        while running and not self.game_over:
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            if not self.won:
                self._handle_input()
                self._update_game_state()
            
            self._render()
            self.clock.tick(60)
        
        pygame.quit()

    def _handle_input(self) -> None:
        """Handle user input for paddle movement."""
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
        
        self.paddle.move(direction)

    def _update_game_state(self) -> None:
        """Update the game state including ball movement and collision detection."""
        # Move the ball
        self.ball.move()
        
        # Check collisions with walls
        if self.ball.x <= 0 or self.ball.x >= self.width:
            self.ball.bounce(horizontal=True)
        if self.ball.y <= 0:
            self.ball.bounce(vertical=True)
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
        
        # Check collisions with bricks
        bricks_to_remove = []
        for brick in self.bricks:
            if check_brick_collision(self.ball, brick):
                bricks_to_remove.append(brick)
                self.ball.bounce(vertical=True)
                self.score.update(10)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            brick.destroy()
            self.bricks.remove(brick)
        
        # Check win condition
        if len(self.bricks) == 0:
            self.won = True
            self.game_over = True
        
        # Check if ball is out of bounds (lose a life)
        if self.ball.y > self.height:
            self.lives -= 1
            if self.lives <= 0:
                self.game_over = True
            else:
                # Reset ball position
                self.ball.x = self.width // 2
                self.ball.y = self.height // 2
                self.ball.dx = 5
                self.ball.dy = 5

    def _render(self) -> None:
        """Render all game elements to the screen."""
        if self.screen is None:
            return
        
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
        )
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw bricks
        for brick in self.bricks:
            if brick.exists:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (brick.x, brick.y, brick.width, brick.height)
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Draw win/lose message
        if self.won:
            win_text = font.render("You Win!", True, (0, 255, 0))
            text_rect = win_text.get_rect(center=(self.width//2, self.height//2))
            self.screen.blit(win_text, text_rect)
        elif self.game_over:
            lose_text = font.render("Game Over", True, (255, 0, 0))
            text_rect = lose_text.get_rect(center=(self.width//2, self.height//2))
            self.screen.blit(lose_text, text_rect)
        
        pygame.display.flip()