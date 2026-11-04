"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the overall game flow, including initializing
game components, running the main game loop, and handling game states.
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
    
    Manages the game's main loop, updates game state, and handles
    interactions between game entities.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the Game with screen dimensions and create game components.
        
        Args:
            screen_width (int): Width of the game screen (default: 800).
            screen_height (int): Height of the game screen (default: 600).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game components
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
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                # Alternate colors for visual appeal
                color = (
                    255 if row % 3 == 0 else 0,
                    255 if row % 3 == 1 else 0,
                    255 if row % 3 == 2 else 0
                )
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        self.score = Score()
        
        # Game state
        self.running = False
        self.game_over = False
        self.win = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes Pygame, handles events, updates game state,
        and renders the game until the game ends.
        """
        pygame.init()
        
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        self.game_over = False
        self.win = False
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        self.running = False
            
            if not self.game_over:
                # Update game state
                self._update()
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self._render(screen)
            
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()

    def _update(self) -> None:
        """
        Update game state for one frame.
        
        Handles ball movement, collision detection, and game logic.
        """
        # Move the ball
        self.ball.move()
        
        # Ball collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Ball collision with paddle
        if check_collision(self.ball.rect, self.paddle.rect):
            collision_type = handle_ball_paddle_collision(self.ball.rect, self.paddle.rect)
            if collision_type:
                self.ball.bounce(collision_type)
        
        # Ball collision with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                collision_type = handle_ball_brick_collision(self.ball.rect, brick.rect)
                if collision_type:
                    self.ball.bounce(collision_type)
                    brick.destroy()
                    self.score.update(10)
                break  # Only handle one collision per frame for simplicity
        
        # Check if ball is lost (went below paddle)
        if self.ball.y > self.screen_height:
            self.game_over = True
        
        # Check win condition
        destroyed_bricks = sum(1 for brick in self.bricks if brick.destroyed)
        if self.score.is_win(len(self.bricks), destroyed_bricks):
            self.win = True
            self.game_over = True

    def _render(self, screen: pygame.Surface) -> None:
        """
        Render all game elements to the screen.
        
        Args:
            screen (pygame.Surface): The surface to draw on.
        """
        # Draw ball
        pygame.draw.circle(
            screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw game over or win message
        if self.game_over:
            font = pygame.font.Font(None, 72)
            if self.win:
                text = font.render("YOU WIN!", True, (0, 255, 0))
            else:
                text = font.render("GAME OVER", True, (255, 0, 0))
            
            text_rect = text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            screen.blit(text, text_rect)