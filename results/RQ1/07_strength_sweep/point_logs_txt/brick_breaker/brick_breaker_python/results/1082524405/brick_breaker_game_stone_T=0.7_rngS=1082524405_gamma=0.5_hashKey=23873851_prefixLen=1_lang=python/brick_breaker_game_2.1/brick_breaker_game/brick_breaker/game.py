"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the Brick Breaker game lifecycle and interactions.
    
    Attributes:
        screen_width (int): Width of the game screen.
        screen_height (int): Height of the game screen.
        ball (Ball): The game ball object.
        paddle (Paddle): The game paddle object.
        bricks (List[Brick]): List of brick objects in the game.
        score (Score): The game score tracker.
        running (bool): Flag indicating if the game is running.
        clock (pygame.time.Clock): Clock for controlling frame rate.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default screen size and objects.
        
        Args:
            screen_width (int): Width of the game screen. Defaults to 800.
            screen_height (int): Height of the game screen. Defaults to 600.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball = Ball(400, 300, 5, 5)
        self.paddle = Paddle(360, 550, 80, 10)
        self.bricks: List[Brick] = []
        self.score = Score()
        self.running = False
        self.clock = pygame.time.Clock()

        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks for the game."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Move the ball
            self.ball.move()
            
            # Check for collisions with walls
            self._handle_wall_collisions()
            
            # Check for collisions with paddle
            self._handle_paddle_collision()
            
            # Check for collisions with bricks
            self._handle_brick_collisions()
            
            # Check for game over conditions
            if self._is_game_over():
                self.running = False
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self._draw_ball(screen)
            self._draw_paddle(screen)
            self._draw_bricks(screen)
            self._draw_score(screen)
            
            pygame.display.flip()
            self.clock.tick(60)  # 60 FPS
        
        pygame.quit()

    def _handle_wall_collisions(self) -> None:
        """Handle ball collisions with screen walls."""
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Bottom wall (lose life)
        if self.ball.y + self.ball.radius >= self.screen_height:
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.dx = 5
            self.ball.dy = 5

    def _handle_paddle_collision(self) -> None:
        """Handle ball collision with the paddle."""
        paddle_bounds = self.paddle.get_bounds()
        ball_bounds = (
            self.ball.x - self.ball.radius,
            self.ball.y - self.ball.radius,
            self.ball.radius * 2,
            self.ball.radius * 2
        )
        
        # Simple AABB collision detection
        if (ball_bounds[0] < paddle_bounds[0] + paddle_bounds[2] and
            ball_bounds[0] + ball_bounds[2] > paddle_bounds[0] and
            ball_bounds[1] < paddle_bounds[1] + paddle_bounds[3] and
            ball_bounds[1] + ball_bounds[3] > paddle_bounds[1]):
            
            # Bounce off the top of the paddle
            self.ball.bounce(vertical=True)
            
            # Add some angle based on where the ball hits the paddle
            paddle_center = paddle_bounds[0] + paddle_bounds[2] / 2
            ball_center = self.ball.x
            offset = (ball_center - paddle_center) / (paddle_bounds[2] / 2)
            self.ball.dx = offset * 5  # Adjust horizontal speed based on hit position

    def _handle_brick_collisions(self) -> None:
        """Handle ball collisions with bricks."""
        for brick in self.bricks[:]:  # Iterate over a copy of the list
            if not brick.is_destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(10)  # Add 10 points for each brick destroyed

    def _is_game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        # Check if all bricks are destroyed
        if all(brick.is_destroyed for brick in self.bricks):
            return True
        
        # Check if ball fell below the screen (player lost)
        if self.ball.y > self.screen_height:
            return True
        
        return False

    def _draw_ball(self, screen: pygame.Surface) -> None:
        """Draw the ball on the screen.
        
        Args:
            screen (pygame.Surface): The screen surface to draw on.
        """
        pygame.draw.circle(
            screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )

    def _draw_paddle(self, screen: pygame.Surface) -> None:
        """Draw the paddle on the screen.
        
        Args:
            screen (pygame.Surface): The screen surface to draw on.
        """
        pygame.draw.rect(
            screen,
            (255, 255, 255),
            (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
        )

    def _draw_bricks(self, screen: pygame.Surface) -> None:
        """Draw all bricks on the screen.
        
        Args:
            screen (pygame.Surface): The screen surface to draw on.
        """
        for brick in self.bricks:
            if not brick.is_destroyed:
                pygame.draw.rect(
                    screen,
                    (255, 0, 0),
                    (brick.x, brick.y, brick.width, brick.height)
                )

    def _draw_score(self, screen: pygame.Surface) -> None:
        """Draw the current score on the screen.
        
        Args:
            screen (pygame.Surface): The screen surface to draw on.
        """
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))