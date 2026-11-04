"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, manages game entities,
and handles the overall game state and flow.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game loop, game entities, and the overall
    game state including scoring and win/loss conditions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (int): Width of the game screen (default: 800).
            screen_height (int): Height of the game screen (default: 600).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height - 50)
        self.paddle = Paddle(screen_width // 2 - 50, screen_height - 20)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Score tracking
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        self.won = False
        self.lost = False

    def _create_bricks(self) -> None:
        """Create the brick layout for the game."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 60
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Different colors for different rows (simplified)
                points = 10 + row * 5
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling events,
        updating game state, and rendering the display.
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
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Keep paddle within screen bounds
            paddle_bounds = self.paddle.get_bounds()
            if paddle_bounds[0] < 0:
                self.paddle.set_position(0, paddle_bounds[1])
            elif paddle_bounds[0] + paddle_bounds[2] > self.screen_width:
                self.paddle.set_position(
                    self.screen_width - paddle_bounds[2], 
                    paddle_bounds[1]
                )
            
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Update score
            self.score.update(self.bricks)
            
            # Check win/lose conditions
            if self.score.is_game_won():
                self.won = True
                self.running = False
            elif self.score.is_game_lost():
                self.lost = True
                self.running = False
            
            # Draw everything
            self._draw()
            
            # Control frame rate
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball and wall collisions
        ball_pos = self.ball.get_position()
        ball_radius = self.ball.radius
        
        if ball_pos[0] - ball_radius <= 0 or ball_pos[0] + ball_radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if ball_pos[1] - ball_radius <= 0:
            self.ball.bounce(vertical=True)
        if ball_pos[1] + ball_radius >= self.screen_height:
            # Ball hit bottom - lose a life
            self.score.lose_life()
            # Reset ball position
            self.ball.set_position(self.screen_width // 2, self.screen_height - 50)
            self.ball.set_velocity(0, 0)  # Stop the ball temporarily
        
        # Ball and paddle collision
        paddle_bounds = self.paddle.get_bounds()
        if check_collision(
            ball_pos[0], ball_pos[1], ball_radius,
            paddle_bounds[0], paddle_bounds[1], 
            paddle_bounds[2], paddle_bounds[3]
        ):
            self.ball.bounce(vertical=True)
            # Adjust ball direction based on where it hits the paddle
            paddle_center = paddle_bounds[0] + paddle_bounds[2] / 2
            ball_center = ball_pos[0]
            offset = (ball_center - paddle_center) / (paddle_bounds[2] / 2)
            # Set new angle based on hit position
            new_angle = offset * 0.5  # Adjust angle based on hit position
            self.ball.set_velocity(
                self.ball.get_speed() * new_angle,
                -abs(self.ball.get_velocity()[1])  # Ensure upward movement
            )
        
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_bounds = brick.get_bounds()
                if check_collision(
                    ball_pos[0], ball_pos[1], ball_radius,
                    brick_bounds[0], brick_bounds[1],
                    brick_bounds[2], brick_bounds[3]
                ):
                    # Destroy brick and update score
                    brick.destroy()
                    self.score.add_points(brick.get_points())
                    
                    # Bounce ball (simple bounce)
                    self.ball.bounce(vertical=True)

    def _draw(self) -> None:
        """Draw all game elements to the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        ball_pos = self.ball.get_position()
        pygame.draw.circle(
            self.screen, 
            (255, 255, 255), 
            (int(ball_pos[0]), int(ball_pos[1])), 
            int(self.ball.radius)
        )
        
        # Draw paddle
        paddle_bounds = self.paddle.get_bounds()
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            pygame.Rect(
                int(paddle_bounds[0]), 
                int(paddle_bounds[1]), 
                int(paddle_bounds[2]), 
                int(paddle_bounds[3])
            )
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_bounds = brick.get_bounds()
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    pygame.Rect(
                        int(brick_bounds[0]),
                        int(brick_bounds[1]),
                        int(brick_bounds[2]),
                        int(brick_bounds[3])
                    )
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.get_lives()}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()