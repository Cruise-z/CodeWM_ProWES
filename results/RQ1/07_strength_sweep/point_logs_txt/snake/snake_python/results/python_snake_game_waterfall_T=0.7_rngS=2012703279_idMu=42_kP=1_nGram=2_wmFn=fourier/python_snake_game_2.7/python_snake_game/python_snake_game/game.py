"""
Game orchestration module for the Snake Game.

This module implements the main game lifecycle and coordinates
between the snake, food, and collision detection components.
"""

from typing import Tuple
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game loop and manages game state.
    
    This class handles the game's main execution flow, including
    input processing, game updates, and rendering.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20, fps: int = 10) -> None:
        """
        Initialize the Game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment and grid cell in pixels
            fps: Frames per second for the game loop
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        self.fps = fps
        
        # Initialize game components
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=screen_width // segment_size,
                        grid_height=screen_height // segment_size,
                        segment_size=segment_size)
        self.collision = Collision(screen_width=screen_width,
                                  screen_height=screen_height,
                                  segment_size=segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Sets up the Pygame window, processes events, updates game state,
        and renders the display.
        
        Returns:
            A string indicating the game result ('quit' or 'game_over')
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Create clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Initial food generation
        self.food.generate_food(self.snake.get_all_positions())
        
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "quit"
                
                if event.type == pygame.KEYDOWN:
                    # Handle arrow key inputs for direction changes
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
            
            # Update game state
            self._update()
            
            # Render everything
            self._render(screen)
            
            # Control frame rate
            clock.tick(self.fps)
        
        return "game_over"
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        Handles snake movement, collision detection, and food management.
        """
        # Move the snake
        self.snake.move()
        
        # Get current positions
        snake_positions = self.snake.get_all_positions()
        snake_head = self.snake.get_head_position()
        food_position = self.food.get_position()
        
        # Check for collisions
        collisions = self.collision.check_collision(
            snake_head=snake_head,
            snake_positions=snake_positions,
            food_position=food_position
        )
        
        # Handle collisions
        if collisions['with_self'] or collisions['with_boundary']:
            self.running = False
            return
        
        if collisions['with_food']:
            # Snake ate the food
            self.snake.grow()
            self.score += 1
            self.food.mark_as_eaten()
            self.food.generate_food(snake_positions)
    
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: The Pygame surface to draw on
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.get_all_positions():
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw the food
        if not self.food.is_food_eaten():
            food_pos = self.food.get_position()
            pygame.draw.rect(
                screen,
                (255, 0, 0),  # Red color
                pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
            )
        
        # Update the display
        pygame.display.flip()