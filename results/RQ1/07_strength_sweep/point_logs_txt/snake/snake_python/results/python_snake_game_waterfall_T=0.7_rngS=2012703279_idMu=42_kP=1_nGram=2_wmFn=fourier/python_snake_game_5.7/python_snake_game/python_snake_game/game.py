"""
Game orchestration module for the Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game loop and manages game state.
    
    This class handles the game lifecycle including initialization,
    updating game state, and checking for game over conditions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20):
        """
        Initialize the Game with specified screen dimensions and segment size.
        
        Args:
            screen_width: The width of the game screen in pixels.
            screen_height: The height of the game screen in pixels.
            segment_size: The width and height of each snake segment in pixels.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize game components
        self.snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self.food = Food(screen_width, screen_height, segment_size)
        self.food.generate_food()
        
        # Game state
        self.running = True
        self.score = 0
        self.game_over = False

    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if game exits normally.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Set up the clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle direction changes
                    if event.key == pygame.K_UP:
                        self.snake.change_direction("UP")
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction("DOWN")
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction("LEFT")
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction("RIGHT")
                        
            # Update game state if not game over
            if not self.game_over:
                self._update_game_state()
            
            # Draw everything
            self._draw_game(screen)
            
            # Control the frame rate
            clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.quit()
        
        if self.game_over:
            return "game_over"
        return None

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, food consumption,
        and collision detection.
        """
        # Move the snake
        self.snake.move()
        
        # Get snake head position
        snake_head = self.snake.get_head()
        
        # Check for food collision
        if Collision.check_snake_food_collision(
            snake_head, 
            self.food.get_position()
        ):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.consume()
            self.food.generate_food()
            self.score += 1
            
        # Check for boundary collision
        if Collision.check_snake_boundary_collision(
            snake_head, 
            self.screen_width, 
            self.screen_height,
            self.segment_size
        ):
            self.game_over = True
            
        # Check for self collision
        if Collision.check_snake_self_collision(
            self.snake.get_body()
        ):
            self.game_over = True

    def _draw_game(self, screen) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on.
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.get_body():
            pygame.draw.rect(
                screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw the food
        if not self.food.is_consumed():
            food_pos = self.food.get_position()
            pygame.draw.rect(
                screen, 
                (255, 0, 0),  # Red color
                pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
            )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            screen.blit(game_over_text, text_rect)
        
        # Update the display
        pygame.display.flip()