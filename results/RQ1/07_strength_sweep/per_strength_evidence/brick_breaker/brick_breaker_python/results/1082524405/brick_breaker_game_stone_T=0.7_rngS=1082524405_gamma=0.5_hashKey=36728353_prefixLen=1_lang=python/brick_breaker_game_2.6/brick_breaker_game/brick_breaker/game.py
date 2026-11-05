"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_paddle_collision,
    check_brick_collision,
    resolve_ball_paddle_collision,
    resolve_ball_brick_collision
)
from .score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Different colors for different rows (simplified)
                points = 10 * (row + 1)
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))
        
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False

    def run(self) -> str:
        """Run the main game loop.

        Returns:
            str: A message indicating the game has ended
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
            
            # Render the game
            self._render(screen)
            
            # Control frame rate
            clock.tick(60)
        
        pygame.quit()
        return "Game completed successfully"

    def _update(self) -> None:
        """Update game entities and handle collisions."""
        # Move the ball
        self.ball.move()
        
        # Move the paddle (simple AI for demo purposes)
        # In a real game, this would respond to user input
        paddle_center_x = self.paddle.get_position()[0] + self.paddle.width / 2
        ball_center_x, _ = self.ball.get_position()
        
        # Simple AI: move paddle towards ball
        if ball_center_x < paddle_center_x - 5:
            self.paddle.move(-1)
        elif ball_center_x > paddle_center_x + 5:
            self.paddle.move(1)
        else:
            self.paddle.move(0)
        
        # Handle wall collisions
        ball_left, ball_top, ball_right, ball_bottom = self.ball.get_bounding_box()
        
        if ball_left <= 0 or ball_right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        
        if ball_top <= 0:
            self.ball.bounce(vertical=True)
        
        # Handle paddle collision
        paddle_left, paddle_top, paddle_right, paddle_bottom = self.paddle.get_bounding_box()
        if check_paddle_collision(
            ball_left, ball_top, ball_right, ball_bottom,
            paddle_left, paddle_top, paddle_right, paddle_bottom
        ):
            # Resolve collision
            ball_dx, ball_dy = self.ball.dx, self.ball.dy
            new_dx, new_dy = resolve_ball_paddle_collision(
                ball_left, ball_top, ball_right, ball_bottom,
                paddle_left, paddle_top, paddle_right, paddle_bottom,
                ball_dx, ball_dy
            )
            self.ball.dx = new_dx
            self.ball.dy = new_dy
        
        # Handle brick collisions
        for brick in self.bricks:
            if brick.is_destroyed():
                continue
                
            brick_left, brick_top, brick_right, brick_bottom = brick.get_bounding_box()
            if check_brick_collision(
                ball_left, ball_top, ball_right, ball_bottom,
                brick_left, brick_top, brick_right, brick_bottom
            ):
                # Destroy brick
                if brick.destroy():
                    self.score.increment_bricks_destroyed()
                    self.score.update(brick.get_points())
                
                # Resolve collision
                ball_dx, ball_dy = self.ball.dx, self.ball.dy
                new_dx, new_dy = resolve_ball_brick_collision(
                    ball_left, ball_top, ball_right, ball_bottom,
                    brick_left, brick_top, brick_right, brick_bottom,
                    ball_dx, ball_dy
                )
                self.ball.dx = new_dx
                self.ball.dy = new_dy
        
        # Check if ball is out of bounds (loss condition)
        if ball_bottom > self.screen_height:
            # Reset ball position for demo
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.dx = self.ball.speed
            self.ball.dy = -self.ball.speed
        
        # Check win condition
        if self.score.is_win():
            # Reset game for demo purposes
            self._reset_game()

    def _render(self, screen) -> None:
        """Render the game entities on the screen."""
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw ball
        ball_x, ball_y = self.ball.get_position()
        pygame.draw.circle(screen, (255, 255, 255), (int(ball_x), int(ball_y)), int(self.ball.radius))
        
        # Draw paddle
        paddle_x, paddle_y = self.paddle.get_position()
        pygame.draw.rect(screen, (0, 255, 0), 
                        (int(paddle_x), int(paddle_y), int(self.paddle.width), int(self.paddle.height)))
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_x, brick_y = brick.get_position()
                pygame.draw.rect(screen, (255, 0, 0),
                                (int(brick_x), int(brick_y), int(brick.width), int(brick.height)))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def _reset_game(self) -> None:
        """Reset the game state for a new round."""
        # Reset ball position
        self.ball.x = self.screen_width // 2
        self.ball.y = self.screen_height // 2
        self.ball.dx = self.ball.speed
        self.ball.dy = -self.ball.speed
        
        # Reset paddle position
        self.paddle.set_position(self.screen_width // 2 - 40, self.screen_height - 30)
        
        # Reset bricks
        for brick in self.bricks:
            brick.destroyed = False
        
        # Reset score
        self.score._bricks_destroyed = 0