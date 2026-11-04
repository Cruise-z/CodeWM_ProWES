"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the game loop and manages game state.
    
    This class handles the initialization of game components, the main game loop,
    user input processing, and game state management including win/lose conditions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20, initial_speed: int = 10) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
            initial_speed: Initial speed of the game loop (frames per second)
        """
        # Game configuration
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        self._initial_speed = initial_speed
        
        # Game components
        self._snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self._food = Food(segment_size=segment_size)
        self._collision = Collision()
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Initialize Pygame display
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        self._clock = pygame.time.Clock()
        
        # Generate initial food
        self._food.generate_food(
            bounds=(screen_width, screen_height),
            snake_segments=self._snake.segments
        )

    def _handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection, and food generation.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        bounds = (self._screen_width, self._screen_height)
        
        # Check wall collision
        if self._collision.check_wall_collision(self._snake, bounds):
            self._game_over = True
            return
            
        # Check food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake and increase score
            self._snake.grow()
            self._score += 1
            
            # Generate new food
            self._food.generate_food(
                bounds=bounds,
                snake_segments=self._snake.segments
            )
            
        # Check self collision (optional, as wall collision already covers this)
        # This is just for completeness and could be removed if wall collision is sufficient
        if self._collision.check_self_collision(self._snake):
            self._game_over = True

    def _draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        
        Renders the snake, food, and score information.
        """
        # Fill the screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
            
        # Draw food
        if self._food.generated:
            pygame.draw.rect(
                self._screen,
                (255, 0, 0),  # Red color
                pygame.Rect(self._food.position[0], self._food.position[1], 
                          self._segment_size, self._segment_size)
            )
            
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the flow of the game, handling input, updating game state,
        rendering the display, and managing game over conditions.
        
        Returns:
            A string indicating the outcome of the game ("game_over" or "quit")
        """
        running = True
        
        while running and not self._game_over:
            # Handle user input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game()
            
            # Control game speed
            self._clock.tick(self._initial_speed)
            
            # Check for quit event
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
        # Clean up and return result
        pygame.display.quit()
        return "game_over" if self._game_over else "quit"