"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    bird.flap()
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird apply_gravity method."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_velocity + gravity


def test_bird_update_position():
    """Test Bird update_position method."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_velocity = bird.vy
    bird.update_position()
    assert bird.y == initial_y + initial_velocity


def test_bird_bounds():
    """Test Bird bounds calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and basic properties."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe move method."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    initial_x = pipe.x
    dx = 2.0
    pipe.move(dx)
    assert pipe.x == initial_x + dx


def test_pipe_gap_bounds():
    """Test Pipe gap_bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200 - 150 / 2
    assert gap_bottom == 200 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body_regions calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    # Upper pipe region (from top to gap_top)
    expected_upper = (300, 0, 350, 125)
    # Lower pipe region (from gap_bottom to bottom)
    expected_lower = (300, 475, 350, 600)
    assert upper_rect == expected_upper
    assert lower_rect == expected_lower


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird is not None
    assert isinstance(game.bird, Bird)
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test Game add_pipe method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert len(game.pipes) == 1
    assert isinstance(pipe, Pipe)
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_basic_movement():
    """Test basic Game step with gravity and movement."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Initial state
    state = game.get_state()
    initial_bird_y = state['bird']['y']
    initial_bird_vy = state['bird']['vy']
    initial_pipe_x = state['pipes'][0]['x']
    
    # Step the game
    game.step()
    
    # Check bird position changed due to gravity
    state = game.get_state()
    new_bird_y = state['bird']['y']
    new_bird_vy = state['bird']['vy']
    new_pipe_x = state['pipes'][0]['x']
    
    # Bird should fall due to gravity
    assert new_bird_y > initial_bird_y
    # Bird's velocity should increase
    assert new_bird_vy > initial_bird_vy
    # Pipe should move left
    assert new_pipe_x < initial_pipe_x


def test_game_flap():
    """Test Game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    initial_velocity = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_velocity - game.bird.flap_impulse


def test_game_collision_with_boundary():
    """Test Game collision with world boundaries."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    # Move bird below the screen
    game.bird.y = 700
    game.bird.vy = 0
    
    game.step()
    
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_collision_with_pipe():
    """Test Game collision with pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    # Place a pipe directly in front of the bird
    game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    # Position bird to collide with pipe
    game.bird.x = 160
    game.bird.y = 290
    
    game.step()
    
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test Game scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    # Add a pipe and position bird to pass it
    game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    game.bird.x = 160
    game.bird.y = 290
    
    # Make sure bird is in a position where it passes the pipe
    while game.bird.x < 200:
        game.step()
    
    # Bird should now be past the pipe and score should increase
    state = game.get_state()
    # Score should be 1 after passing one pipe
    assert state['score'] == 1


def test_game_reset():
    """Test Game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.bird.y = 700  # Make it collide
    game.step()
    
    # At this point, game should be over
    assert game.state == 'game_over'
    
    # Reset the game
    game.reset()
    
    # After reset, game should be running again
    state = game.get_state()
    assert state['state'] == 'running'
    assert state['score'] == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    # Bird should be reset to initial position
    assert game.bird.x == 100
    assert game.bird.y == 300
    # Pipes should be cleared
    assert game.pipes == []


def test_game_completion():
    """Test Game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    # Set end_when_no_pipes to True
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off-screen
    game.add_pipe(x=-100, width=50, gap_y=200, gap_size=150)
    # Move the pipe far enough to be inactive
    for _ in range(20):
        game.step()
    
    # Now there should be no active pipes
    state = game.get_state()
    # If end_when_no_pipes is True, game should be completed
    assert state['state'] == 'completed'


def test_deterministic_behavior():
    """Test that game behaves deterministically."""
    # Create two identical games
    game1 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game2 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add same pipes to both
    game1.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game2.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Run both games through same sequence of actions
    for i in range(10):
        if i % 3 == 0:
            game1.flap()
            game2.flap()
        
        game1.step()
        game2.step()
        
        state1 = game1.get_state()
        state2 = game2.get_state()
        
        # Check that both games behave identically
        assert state1['bird']['x'] == state2['bird']['x']
        assert state1['bird']['y'] == state2['bird']['y']
        assert state1['bird']['vy'] == state2['bird']['vy']
        assert state1['score'] == state2['score']
        assert state1['state'] == state2['state']