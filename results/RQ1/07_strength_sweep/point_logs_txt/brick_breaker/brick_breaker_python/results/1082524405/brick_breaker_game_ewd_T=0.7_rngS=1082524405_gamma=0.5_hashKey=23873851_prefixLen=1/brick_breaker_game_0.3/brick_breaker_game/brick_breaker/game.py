"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's lifecycle, managing the ball, paddle,
bricks, and score while handling the main game loop and event processing.
"""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision
from brick_breaker.score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.

    This class manages the game state, including the ball, paddle, bricks,
    and score, and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize a new Game instance.

        Args:
            screen_width (int): Width of the game screen. Defaults to 800.
            screen_height (int): Height of the game screen. Defaults to 600.
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            radius=10
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 50,
            width=100,
            height=10
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Score management
        self.score = Score(lives=3)
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """
        Create the brick layout for the game.
        """
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height, points=10)
                self.bricks.append(brick)

    def _handle_events(self) -> None:
        """
        Handle pygame events during the game loop.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update_game_state(self) -> None:
        """
        Update the game state including ball movement, collision detection,
        and score updates.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle based on input (simplified for this example)
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left', self.screen_width)
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right', self.screen_width)
            
        # Ball collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Ball collision with paddle
        paddle_rect = self.paddle.get_rect()
        ball_rect = (self.ball.x - self.ball.radius, self.ball.y - self.ball.radius, 
                    self.ball.radius * 2, self.ball.radius * 2)
        if check_collision(paddle_rect, ball_rect):
            self.ball.bounce('vertical')
            
        # Ball collision with bricks
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                ball_rect = (self.ball.x - self.ball.radius, self.ball.y - self.ball.radius, 
                            self.ball.radius * 2, self.ball.radius * 2)
                if check_collision(brick_rect, ball_rect):
                    brick.destroy()
                    self.ball.bounce('vertical')
                    break  # Only process one collision per frame
                    
        # Ball falls below paddle
        if self.ball.y - self.ball.radius > self.screen_height:
            self.score.lose_life()
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            
        # Update score
        self.score.update(self.bricks)
        
        # Check game over conditions
        if self.score.is_game_over():
            self.running = False
        elif self.score.is_game_won():
            self.running = False

    def _draw_objects(self) -> None:
        """
        Draw all game objects to the screen.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (int(self.ball.x), int(self.ball.y)), 
                          int(self.ball.radius))
        
        # Draw paddle
        paddle_rect = self.paddle.get_rect()
        pygame.draw.rect(self.screen, (0, 255, 0), paddle_rect)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                pygame.draw.rect(self.screen, (255, 0, 0), brick_rect)
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.get_lives()}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update_game_state()
            self._draw_objects()
            self.clock.tick(60)  # 60 FPS
            
        pygame.quit()