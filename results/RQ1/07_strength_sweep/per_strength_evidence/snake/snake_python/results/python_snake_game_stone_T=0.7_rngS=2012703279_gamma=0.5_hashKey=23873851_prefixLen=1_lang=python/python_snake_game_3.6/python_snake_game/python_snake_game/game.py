"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, List
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game mechanics.
    
    This class manages the game state, including the snake, food, and
    collision detection, and controls the main game loop.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
        """
        # Initialize game components
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=screen_width // segment_size,
                        grid_height=screen_height // segment_size,
                        segment_size=segment_size)
        self.collision = Collision(screen_width=screen_width,
                                  screen_height=screen_height,
                                  segment_size=segment_size)
        
        # Game state
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        self.score = 0
        self.game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # Initialize pygame
        pygame.init()
        
        # Create game window
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self.game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key inputs for snake direction
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
            
            # Update game state
            self._update_game_state()
            
            # Render everything
            self._render(screen)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Cleanup
        pygame.quit()
        
        return "success" if not self.game_over else "game_over"
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection,
        and food generation.
        """
        # Move the snake
        self.snake.move()
        
        # Get snake head and body positions
        head_position = self.snake.head
        body_segments = self.snake.body
        
        # Check for collisions
        if (self.collision.check_wall_collision(head_position) or
            self.collision.check_self_collision(head_position, body_segments)):
            self.game_over = True
            return
        
        # Check for food collision
        if self.collision.check_food_collision(head_position, self.food.get_position()):
            # Grow snake and increase score
            self.snake.grow()
            self.score += 1
            
            # Generate new food position
            snake_segments = self.snake.get_segments()
            self.food.generate_food(snake_segments)
    
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to render to
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(screen, (0, 255, 0), 
                           pygame.Rect(segment[0], segment[1], 
                                     self.segment_size, self.segment_size))
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(screen, (255, 0, 0), 
                       pygame.Rect(food_pos[0], food_pos[1], 
                                 self.segment_size, self.segment_size))
        
        # Update display
        pygame.display.flip()