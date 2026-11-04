"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game.
    
    This class manages the game state, handles user input, updates game objects,
    and controls the main game loop.
    """

    def __init__(self, screen_width: int = 500, screen_height: int = 500):
        """
        Initialize the game with screen dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._cell_size = 10
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(
            grid_width=self._screen_width // self._cell_size,
            grid_height=self._screen_height // self._cell_size
        )
        self._collision = Collision(
            grid_width=self._screen_width // self._cell_size,
            grid_height=self._screen_height // self._cell_size
        )
        
        # Game state
        self._running = False
        self._game_over = False
        self._score = 0

    def _handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        """
        keys = pygame.key.get_pressed()
        
        if keys[pygame.K_UP]:
            self._snake.change_direction("UP")
        elif keys[pygame.K_DOWN]:
            self._snake.change_direction("DOWN")
        elif keys[pygame.K_LEFT]:
            self._snake.change_direction("LEFT")
        elif keys[pygame.K_RIGHT]:
            self._snake.change_direction("RIGHT")

    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_type = self._collision.check_collision(self._snake, self._food)
        
        if collision_type == "FOOD":
            # Snake ate food
            self._snake.grow()
            self._score += 1
            self._food.generate_food(self._snake.segments)
        elif collision_type == "SELF" or collision_type == "BOUNDARY":
            # Game over conditions
            self._game_over = True

    def _draw_game_objects(self, screen: pygame.Surface) -> None:
        """
        Draw all game objects on the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                screen,
                (0, 255, 0),
                pygame.Rect(
                    segment[0] * self._cell_size,
                    segment[1] * self._cell_size,
                    self._cell_size,
                    self._cell_size
                )
            )
        
        # Draw food
        if not self._food.is_eaten:
            pygame.draw.rect(
                screen,
                (255, 0, 0),
                pygame.Rect(
                    self._food.position[0] * self._cell_size,
                    self._food.position[1] * self._cell_size,
                    self._cell_size,
                    self._cell_size
                )
            )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the result of the game run
        """
        # Initialize pygame
        pygame.init()
        
        # Create game window
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Python Snake Game")
        clock = pygame.time.Clock()
        
        # Generate initial food
        self._food.generate_food(self._snake.segments)
        
        # Main game loop
        self._running = True
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                    
            if not self._game_over:
                # Handle input
                self._handle_input()
                
                # Update game state
                self._update_game_state()
            
            # Draw everything
            self._draw_game_objects(screen)
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)
        
        # Clean up
        pygame.quit()
        
        if self._game_over:
            return "GAME_OVER"
        else:
            return "EXITED"

    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score
        """
        return self._score

    @property
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over