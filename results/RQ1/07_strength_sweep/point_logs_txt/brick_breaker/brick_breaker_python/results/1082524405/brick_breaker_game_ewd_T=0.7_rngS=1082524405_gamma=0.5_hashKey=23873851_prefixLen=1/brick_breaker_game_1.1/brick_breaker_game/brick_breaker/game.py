"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, entity updates, and
collision handling to create a complete gaming experience.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, updates all entities, handles
    collisions, and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen size and entities.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = (screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = 50 + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y))
        
        # Game state
        self.score = Score()
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes Pygame, sets up the display, and runs the game until
        the user closes the window or the game ends.
        """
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
            
            # Update game state
            self._update()
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self._render(screen)
            
            # Cap the frame rate
            clock.tick(60)
            
            # Check if game should end
            if self.score.is_game_over(self.bricks):
                self.running = False
        
        pygame.quit()

    def _update(self) -> None:
        """
        Update all game entities and handle collisions.
        
        This method updates the ball's position, checks for collisions
        with the paddle and bricks, and updates the score accordingly.
        """
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
        
        # Handle paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                break  # Only process first collision per frame
        
        # Update score
        self.score.update(self.bricks)
        
        # Handle ball going below screen (lose life)
        if self.ball.rect.top > self.screen_height:
            self.score.lose_life()
            # Reset ball position
            self.ball.rect.x = self.screen_width // 2
            self.ball.rect.y = self.screen_height // 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0

    def _render(self, screen: pygame.Surface) -> None:
        """
        Render all game entities to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Draw paddle
        pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
        
        # Draw ball
        pygame.draw.circle(screen, (255, 255, 255), 
                          (self.ball.rect.centerx, self.ball.rect.centery),
                          self.ball.radius)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(screen, brick.color, brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
        screen.blit(lives_text, (10, 50))