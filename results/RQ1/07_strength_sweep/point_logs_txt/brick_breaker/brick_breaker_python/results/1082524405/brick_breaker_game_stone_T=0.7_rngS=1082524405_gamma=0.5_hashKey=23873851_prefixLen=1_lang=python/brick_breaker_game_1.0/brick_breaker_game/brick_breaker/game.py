"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, entity updates,
and collision handling.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collision
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, entities, and the main game loop.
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
        self.ball: Ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        self.paddle: Paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30
        )
        
        # Initialize bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = (screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Game state
        self.score: Score = Score()
        self.running: bool = False
        
        # Initialize score with total brick count
        self.score._total_bricks = len(self.bricks)

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes Pygame, handles events, updates game state,
        and renders the game until the user quits.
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
            
            # Get pressed keys for continuous paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self.update()
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self.render(screen)
            
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()

    def update(self) -> None:
        """
        Update the game state for one frame.
        
        Handles ball movement, collision detection, and score updates.
        """
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        handle_wall_collision(self.ball, self.screen_width, self.screen_height)
        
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
        
        # Check for game over or win conditions
        if self.score.is_game_over():
            self.running = False
        elif self.score.is_win():
            self.running = False

    def render(self, screen: pygame.Surface) -> None:
        """
        Render all game entities to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Draw the ball
        pygame.draw.circle(
            screen,
            (255, 255, 255),
            (int(self.ball.rect.centerx), int(self.ball.rect.centery)),
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
        screen.blit(lives_text, (10, 50))