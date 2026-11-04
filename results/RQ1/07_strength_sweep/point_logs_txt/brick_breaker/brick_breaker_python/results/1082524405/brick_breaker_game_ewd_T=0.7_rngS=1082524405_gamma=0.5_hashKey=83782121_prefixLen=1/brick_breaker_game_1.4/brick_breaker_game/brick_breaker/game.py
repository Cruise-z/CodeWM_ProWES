"""
Game lifecycle orchestration for the Brick Breaker game.

This module defines the main Game class that coordinates the game loop,
managing all game entities and their interactions.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision, check_paddle_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """Main game class that orchestrates the Brick Breaker game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        brick_start_y = 50
        
        colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
        
        for row in range(5):
            for col in range(10):
                x = brick_start_x + col * (brick_width + brick_padding)
                y = brick_start_y + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height, colors[row])
                self.bricks.append(brick)
        
        # Game state
        self.score = Score()
        self.running = False
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game loop, event processing, updating game state,
        and rendering the screen.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control frame rate
            self.clock.tick(60)
        
        pygame.quit()

    def _update(self) -> None:
        """
        Update game state including ball movement and collision detection.
        
        This private method handles the core game logic such as ball physics,
        collision detection, and score updates.
        """
        # Move the ball
        self.ball.move()
        
        # Check for collisions with walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
        
        # Check for collisions with bricks
        for brick in self.bricks:
            if check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                break  # Only handle one collision per frame to avoid issues
        
        # Check for collision with paddle
        if check_paddle_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check for loss condition (ball falls below paddle)
        if self.ball.rect.top > self.screen_height:
            self.running = False
        
        # Update score
        self.score.update(self.bricks)
        
        # Check for win condition
        if self.score.check_win_condition(self.bricks):
            self.running = False

    def _render(self) -> None:
        """
        Render all game elements to the screen.
        
        This private method draws the background, ball, paddle, bricks, and score.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen, 
            (255, 255, 255), 
            (self.ball.rect.centerx, self.ball.rect.centery), 
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen, 
            (255, 255, 255), 
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen, 
                    brick.color, 
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()