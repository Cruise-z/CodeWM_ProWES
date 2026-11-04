"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision, handle_ball_collision, check_wall_collisions
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800).
            screen_height: Height of the game screen (default: 600).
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
        self.lives = 3
        self.game_over = False
        self.win = False
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """Create the brick layout for the game."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def _handle_events(self) -> None:
        """Handle user input events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
        
        # Handle paddle movement
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)

    def _update_game_state(self) -> None:
        """Update the game state including positions and collisions."""
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        check_wall_collisions(self.ball, self.screen_width, self.screen_height)
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_collision(self.ball, self.paddle)
        
        # Check collision with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if not brick.is_destroyed and check_collision(self.ball, brick):
                handle_ball_collision(self.ball, brick)
                brick.destroy()
                self.score.update(10)
                break  # Only process one collision per frame
        
        # Check if ball is out of bounds (bottom of screen)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.game_over = True
            else:
                # Reset ball position
                self.ball.x = self.screen_width // 2
                self.ball.y = self.screen_height // 2
                self.ball.speed_x = 5.0
                self.ball.speed_y = -5.0
        
        # Check win condition
        destroyed_bricks = sum(1 for brick in self.bricks if brick.is_destroyed)
        if self.score.is_win(destroyed_bricks, len(self.bricks)):
            self.win = True
            self.game_over = True

    def _render(self) -> None:
        """Render all game entities to the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            self.ball.color,
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            self.paddle.color,
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def run(self) -> str:
        """Run the main game loop.

        Returns:
            str: A message indicating the game ended.
        """
        running = True
        while running and not self.game_over:
            self._handle_events()
            self._update_game_state()
            self._render()
            self.clock.tick(60)  # 60 FPS
            
            # Check if user closed the window
            if pygame.display.get_active() == 0:
                running = False
        
        # Show game over or win message
        if self.win:
            print("Congratulations! You won!")
        else:
            print("Game Over!")
        
        pygame.quit()
        return "Game ended successfully"