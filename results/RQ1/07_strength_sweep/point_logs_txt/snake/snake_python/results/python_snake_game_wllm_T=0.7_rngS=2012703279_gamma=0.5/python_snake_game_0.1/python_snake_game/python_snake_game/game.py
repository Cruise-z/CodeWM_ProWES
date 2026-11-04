"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game lifecycle.
    
    This class manages the game state, updates game elements, and handles
    the main game loop execution.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20, initial_snake_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake segment in pixels
            initial_snake_position: The starting position of the snake's head (x, y)
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        
        # Initialize game components
        self._snake = Snake(initial_snake_position, segment_size)
        self._food = Food(segment_size, screen_width, screen_height)
        self._collision = Collision(segment_size, screen_width, screen_height)
        
        # Game state
        self._score = 0
        self._game_over = False
        
        # Setup Pygame display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        This method handles the game loop, user input, updating game state,
        and rendering the game screen.
        
        Returns:
            A string indicating the game result ("win" or "lose")
        """
        # Initialize Pygame
        pygame.init()
        
        # Game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_input(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        # Return game result
        return "lose" if self._game_over else "win"

    def _handle_input(self, key: int) -> None:
        """
        Handle keyboard input for changing snake direction.
        
        Args:
            key: The pressed key code
        """
        if key == pygame.K_UP:
            self._snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self._snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self._snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self._snake.change_direction((1, 0))

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method moves the snake, checks for collisions, and handles
        food consumption.
        """
        if not self._snake.is_alive:
            self._game_over = True
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        snake_head = self._snake.head
        snake_segments = self._snake.segments
        food_position = self._food.position
        
        collision_results = self._collision.check_collision(
            snake_head, snake_segments, food_position
        )
        
        # Handle collisions
        if collision_results["head_collision"] or collision_results["boundary_collision"]:
            self._snake.reset((100, 100))  # Reset snake position
            self._game_over = True
            return
            
        # Check for food collision
        if collision_results["food_collision"]:
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food(snake_segments)
        
        # Check if food needs to be generated (in case it was eaten)
        if self._food.is_eaten:
            self._food.generate_food(snake_segments)

    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
        
        # Draw food
        if not self._food.is_eaten:
            pygame.draw.rect(
                self._screen,
                (255, 0, 0),  # Red color
                pygame.Rect(self._food.position[0], self._food.position[1], 
                          self._segment_size, self._segment_size)
            )
        
        # Update display
        pygame.display.flip()