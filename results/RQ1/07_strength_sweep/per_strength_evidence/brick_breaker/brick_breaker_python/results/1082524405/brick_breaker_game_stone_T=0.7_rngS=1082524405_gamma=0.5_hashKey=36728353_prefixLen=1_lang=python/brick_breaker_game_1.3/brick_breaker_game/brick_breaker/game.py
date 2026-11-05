"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinates the game entities,
and handles the overall game state and flow.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_wall_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Main game class that orchestrates the brick breaker game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        self._initialize_bricks()
        self.running = False

    def _initialize_bricks(self) -> None:
        """Initialize the bricks in a grid pattern."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and runs the game until 
        the player wins or loses.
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
            
            # Handle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Update game state
            self._update()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self._draw(screen)
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # Cap at 60 FPS
        
        pygame.quit()

    def _update(self) -> None:
        """Update game state including ball movement, collision detection, and scoring."""
        # Move the ball
        self.ball.move()
        
        # Keep paddle within bounds
        self.paddle.clamp_to_bounds(self.screen_width)
        
        # Handle wall collisions
        hit_left_or_right, hit_top_or_bottom = handle_ball_wall_collision(
            self.ball.rect, self.screen_width, self.screen_height
        )
        
        # Handle ball-wall collisions
        if hit_left_or_right:
            self.ball.bounce(horizontal=True)
        if hit_top_or_bottom:
            # Check if player lost (ball went below screen)
            if self.score.is_loss(self.ball.y, self.screen_height):
                self.running = False
            else:
                self.ball.bounce(vertical=True)
        
        # Handle ball-paddle collision
        if check_collision(self.ball.rect, self.paddle.rect):
            collision_type = handle_ball_paddle_collision(self.ball.rect, self.paddle.rect)
            if collision_type == 'horizontal':
                self.ball.bounce(horizontal=True)
            elif collision_type == 'vertical':
                self.ball.bounce(vertical=True)
        
        # Handle ball-brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.exists:
                continue
                
            if check_collision(self.ball.rect, brick.rect):
                collision_type = handle_ball_brick_collision(self.ball.rect, brick.rect)
                if collision_type == 'horizontal':
                    self.ball.bounce(horizontal=True)
                elif collision_type == 'vertical':
                    self.ball.bounce(vertical=True)
                
                # Destroy brick and update score
                brick.destroy()
                bricks_to_remove.append(brick)
                self.score.update(10)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
        
        # Check win condition
        if self.score.is_win(len([b for b in self.bricks if not b.exists]), len(self.bricks)):
            self.running = False

    def _draw(self, screen: pygame.Surface) -> None:
        """Draw all game entities on the screen."""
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
            if brick.exists:
                pygame.draw.rect(
                    screen,
                    (255, 0, 0),
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))