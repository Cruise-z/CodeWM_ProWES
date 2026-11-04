"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """Orchestrates the main game loop and manages game state."""

    def __init__(self) -> None:
        """
        Initialize the game with default settings and create game entities.
        
        Sets up the Pygame display, creates the ball, paddle, bricks, and score
        components, and initializes game state variables.
        """
        # Initialize pygame
        pygame.init()
        
        # Game constants
        self.screen_width = 800
        self.screen_height = 600
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(400, 300, 10, 10)
        self.paddle = Paddle(350, 550, 100, 10)
        
        # Create bricks - 10 rows, 8 columns
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = 50
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Game state
        self.score = Score()
        self.lives = 3
        self.running = True
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        Handles events, updates game state, and renders the game until
        the game is exited or the player runs out of lives.
        """
        while self.running and self.lives > 0:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-self.paddle.speed)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(self.paddle.speed)
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)
        
        # Quit pygame
        pygame.quit()

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the ball, checks for collisions, updates the score, and
        handles game over conditions.
        """
        # Move the ball
        self.ball.move()
        
        # Check for wall collisions
        if self.ball.x <= 0 or self.ball.x >= self.screen_width - self.ball.width:
            self.ball.bounce('x')
        if self.ball.y <= 0:
            self.ball.bounce('y')
        
        # Check for bottom wall collision (lose life)
        if self.ball.y >= self.screen_height:
            self.lives -= 1
            # Reset ball position
            self.ball.x = 400
            self.ball.y = 300
            self.ball.velocity_x = 5.0
            self.ball.velocity_y = -5.0
        
        # Check for paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check for brick collisions
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(10)
                break  # Only handle one collision per frame
        
        # Check win condition
        bricks_destroyed = sum(1 for brick in self.bricks if not brick.alive)
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            print("Congratulations! You won!")
            self.running = False

    def _render(self) -> None:
        """
        Render all game elements to the screen.
        
        Clears the screen and draws the ball, paddle, bricks, score, and lives.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.rect(self.screen, (255, 255, 255), self.ball.rect)
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
        
        # Draw bricks
        for brick in self.bricks:
            if brick.alive:
                pygame.draw.rect(self.screen, (255, 0, 0), brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()