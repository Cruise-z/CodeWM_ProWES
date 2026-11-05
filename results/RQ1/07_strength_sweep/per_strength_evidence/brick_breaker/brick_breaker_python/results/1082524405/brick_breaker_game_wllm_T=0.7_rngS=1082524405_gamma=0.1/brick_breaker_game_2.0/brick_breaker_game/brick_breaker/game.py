"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between different game components.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game controller that orchestrates the Brick Breaker gameplay.
    
    This class handles the game loop, entity management, collision detection,
    and game state transitions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game window (default: 800)
            screen_height: Height of the game window (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Game state
        self.running = False
        
        # Initialize game entities
        self._initialize_entities()

    def _initialize_entities(self) -> None:
        """Initialize all game entities with default positions and properties."""
        # Create ball at center of screen
        ball_x = self.screen_width // 2
        ball_y = self.screen_height // 2
        self.ball = Ball(ball_x, ball_y)
        
        # Create paddle at bottom center
        paddle_x = self.screen_width // 2
        paddle_y = self.screen_height - 50
        self.paddle = Paddle(paddle_x, paddle_y)
        
        # Create bricks in a grid pattern
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        bricks_per_row = 10
        start_x = (self.screen_width - (bricks_per_row * (brick_width + brick_padding))) // 2
        start_y = 50
        
        self.bricks = []
        for row in range(5):
            for col in range(bricks_per_row):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score()

    def _handle_events(self) -> None:
        """Process user input events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update_game_state(self) -> None:
        """Update the game state including positions and collision checks."""
        if not self.ball or not self.paddle:
            return
            
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game this would be controlled by input)
        # For now, we'll just move it slowly back and forth for demo purposes
        if self.paddle.x < 0 or self.paddle.x > self.screen_width:
            self.paddle.speed = -self.paddle.speed
        self.paddle.move(1 if self.paddle.speed > 0 else -1)
        
        # Wall collision - bounce off left/right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
            
        # Wall collision - bounce off top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
            
        # Brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce(vertical=True)
                self.score.update(10)
                break
                
        # Check if ball is below paddle (game over condition)
        if self.ball.y > self.screen_height:
            self.score.set_game_lost()
            
        # Check if all bricks are destroyed (win condition)
        if all(brick.is_destroyed() for brick in self.bricks):
            self.score.set_game_won()

    def _render(self) -> None:
        """Render all game entities to the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        if self.ball:
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                (int(self.ball.x), int(self.ball.y)),
                self.ball.radius
            )
        
        # Draw paddle
        if self.paddle:
            pygame.draw.rect(
                self.screen,
                (255, 255, 255),
                self.paddle.rect
            )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    brick.rect
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over or win message
        if self.score.is_game_lost():
            game_over_text = font.render("Game Over! Press R to restart or Q to quit", True, (255, 255, 255))
            self.screen.blit(game_over_text, (self.screen_width//2 - 200, self.screen_height//2))
        elif self.score.is_game_won():
            win_text = font.render("You Win! Press R to restart or Q to quit", True, (255, 255, 255))
            self.screen.blit(win_text, (self.screen_width//2 - 180, self.screen_height//2))
            
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow including event handling,
        updating game state, and rendering the display.
        """
        self.running = True
        clock = pygame.time.Clock()
        
        while self.running:
            self._handle_events()
            
            # Handle key presses
            keys = pygame.key.get_pressed()
            if keys[pygame.K_q]:
                self.running = False
            if keys[pygame.K_r]:
                # Reset game state
                self._initialize_entities()
            
            if not self.score.is_game_won() and not self.score.is_game_lost():
                self._update_game_state()
            
            self._render()
            clock.tick(60)  # Cap at 60 FPS
            
        pygame.quit()