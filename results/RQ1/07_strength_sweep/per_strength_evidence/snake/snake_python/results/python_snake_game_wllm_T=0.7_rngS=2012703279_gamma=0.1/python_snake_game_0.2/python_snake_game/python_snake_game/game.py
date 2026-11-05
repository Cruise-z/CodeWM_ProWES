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
    Main game class that orchestrates the Snake game.
    
    This class manages the game state, handles user input, updates game objects,
    and controls the main game loop.
    """

    def __init__(self, 
                 screen_size: Tuple[int, int] = (800, 600),
                 grid_size: Tuple[int, int] = (20, 20),
                 initial_speed: int = 10) -> None:
        """
        Initialize the Game with screen and grid parameters.
        
        Args:
            screen_size: Dimensions of the game window (width, height)
            grid_size: Dimensions of the game grid (width, height)
            initial_speed: Initial game speed (frames per second)
        """
        # Game configuration
        self._screen_size = screen_size
        self._grid_size = grid_size
        self._initial_speed = initial_speed
        
        # Game objects
        self._snake = Snake()
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        self._speed = initial_speed
        
        # Pygame setup
        pygame.init()
        self._screen = pygame.display.set_mode(screen_size)
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
    def _handle_events(self) -> None:
        """
        Handle Pygame events including user input.
        
        Processes keyboard input to change snake direction and handle quit events.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key inputs for direction changes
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
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Get current game state
        snake_head = self._snake.head
        snake_segments = self._snake.segments
        food_position = self._food.position
        
        # Check for collisions
        collision_type = self._collision.check_collision(
            snake_head, snake_segments, food_position
        )
        
        # Handle different collision types
        if collision_type == "self" or collision_type == "boundary":
            self._game_over = True
        elif collision_type == "food":
            # Snake ate food
            self._snake.grow()
            self._score += 1
            # Increase speed slightly with each food eaten
            self._speed = min(self._initial_speed + self._score // 3, 20)
            # Generate new food
            self._food.generate_food(snake_segments)
    
    def _draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        
        Renders the snake, food, score, and game over message.
        """
        # Clear screen
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),
                pygame.Rect(
                    segment[0] * (self._screen_size[0] // self._grid_size[0]),
                    segment[1] * (self._screen_size[1] // self._grid_size[1]),
                    self._screen_size[0] // self._grid_size[0],
                    self._screen_size[1] // self._grid_size[1]
                )
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),
            pygame.Rect(
                self._food.position[0] * (self._screen_size[0] // self._grid_size[0]),
                self._food.position[1] * (self._screen_size[1] // self._grid_size[1]),
                self._screen_size[0] // self._grid_size[0],
                self._screen_size[1] // self._grid_size[1]
            )
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_size[0]//2, self._screen_size[1]//2))
            self._screen.blit(game_over_text, text_rect)
            
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press R to restart or Q to quit", True, (255, 255, 255))
            restart_rect = restart_text.get_rect(center=(self._screen_size[0]//2, self._screen_size[1]//2 + 50))
            self._screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def _handle_game_over_input(self) -> None:
        """
        Handle input when game is over.
        
        Allows restarting or quitting the game.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_r:
                    # Restart game
                    self._restart_game()
                elif event.key == pygame.K_q:
                    # Quit game
                    self._game_over = True
    
    def _restart_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.generate_food(self._snake.segments)
        self._score = 0
        self._game_over = False
        self._speed = self._initial_speed
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Controls the flow of the game, handling events, updating state,
        rendering graphics, and managing game over conditions.
        """
        running = True
        
        while running:
            # Handle events
            if self._game_over:
                self._handle_game_over_input()
            else:
                self._handle_events()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game()
            
            # Control game speed
            self._clock.tick(self._speed)
            
            # Check if user wants to quit
            if self._game_over and not self._game_over:
                running = False